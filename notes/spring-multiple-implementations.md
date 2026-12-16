# One Interface, Many Implementations: How Spring Boot Picks the Right One

@Primary, @Qualifier, and the Factory pattern without a single if/else.

When an interface has only one implementation, Spring Boot connects everything for you. Add a second implementation, and your app suddenly refuses to start.

This article explains why that happens and the four ways to fix it. You only need to know what an interface and a constructor are.

---

## The Easy Case: One Implementation

```java
public interface ProductService {
    List<String> getAllProducts();
}

@Service
public class ProductServiceImpl implements ProductService {
    public List<String> getAllProducts() {
        return List.of("Phone", "Laptop");
    }
}
```

The controller asks for the **interface**, not the class:

```java
@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
}
```

We never wrote `new ProductServiceImpl()`. Spring saw that the constructor needs a `ProductService`, found the only class that is one, created it, and passed it in.

This is called **dependency injection**: Spring creates your objects and gives each one what it needs.

---

## How Spring Does It

Spring is not magic. It is ordinary Java code that runs before yours.

**Step 1: Find the classes.** `@SpringBootApplication` tells Spring to look through your main class's package and every package inside it. It picks out classes marked with `@Service`, `@Component`, `@Repository` or `@RestController`.

**Step 2: Give each one a name.** By default, the name is the class name with a small first letter, so `ProductServiceImpl` becomes `productServiceImpl`. You can choose your own name with `@Service("myName")`.

**Step 3: Create the objects.** Spring calls each constructor, just like `new` would. It uses a Java feature called **reflection**, which lets code create objects of classes it only discovers while running.

**Step 4: Store them.** Spring keeps every object in its own big map: name to object. These objects are called **beans**.

**Step 5: Fill in constructors.** When a constructor needs something, Spring looks in its map, finds a bean of the right type, and passes it in.

---

## The Problem: Two Implementations

Now we get products from two shops:

```java
@Service("amazon")
public class AmazonProductService implements ProductService {
    public List<String> getAllProducts() {
        return List.of("Amazon Phone", "Amazon Echo");
    }
}

@Service("flipkart")
public class FlipkartProductService implements ProductService {
    public List<String> getAllProducts() {
        return List.of("Flipkart Laptop", "Flipkart Shoes");
    }
}
```

The controller still asks for one `ProductService`. But Spring now has two. Which one should it give?

Spring does not guess. The app fails to start with an error that says it needed a single bean, but found 2.

There are four ways to tell Spring what you want.

---

## Way 1: @Primary, a Default

```java
@Service("amazon")
@Primary
public class AmazonProductService implements ProductService { ... }
```

`@Primary` means "if someone asks for a `ProductService` and does not say which one, give them this one."

**Use it when** one implementation is the normal choice, and the other is used only in a few places.

---

## Way 2: @Qualifier, Choose by Name

```java
@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(@Qualifier("flipkart") ProductService productService) {
        this.productService = productService;
    }
}
```

`@Qualifier("flipkart")` asks for the bean with exactly that name. It wins over `@Primary`.

**Use it when** different classes need different implementations.

**Watch out with Lombok:** by default, `@RequiredArgsConstructor` does not copy `@Qualifier` into the constructor it creates, so your choice can be ignored. Write the constructor yourself, or set up Lombok's `copyableAnnotations` option.

---

## Way 3: The Factory Pattern with a Map

Ways 1 and 2 decide **once, when the app starts**. But what if the user decides, on each request?

```
GET /products/amazon    → use Amazon
GET /products/flipkart  → use Flipkart
```

This is the job of the **Factory pattern**: give me a type, and I return the right object.

The usual way is a chain of if/else:

```java
if (type.equals("amazon")) return amazonService;
else if (type.equals("flipkart")) return flipkartService;
```

Every new shop means another `if`. Spring offers something much cleaner.

### Ask Spring for all of them

```java
// ProductServiceFactory.java
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class ProductServiceFactory {

    private final Map<String, ProductService> services;

    public ProductServiceFactory(Map<String, ProductService> services) {
        this.services = services;
        System.out.println("Factory got: " + services.keySet());
    }

    public ProductService get(String type) {
        ProductService service = services.get(type);
        if (service == null) {
            throw new IllegalArgumentException("Unknown type: " + type);
        }
        return service;
    }
}
```

When you start the app, it prints:

```
Factory got: [amazon, flipkart]
```

We never filled that map. **Spring did.**

### Where does the map come from?

It is the same constructor injection as before. Spring reads the constructor's parameter type and sees `Map<String, ProductService>`. It has a rule for that: "give every bean of type `ProductService`, using each bean's name as the key."

So Spring goes through its own big map, keeps only the `ProductService` beans, and passes them in. In plain Java, it would look like this:

```java
Map<String, ProductService> services = new HashMap<>();
services.put("amazon", new AmazonProductService());
services.put("flipkart", new FlipkartProductService());

new ProductServiceFactory(services);
```

Spring writes that part for you. This is called **collection injection**, and Spring has supported it since version 2.5, in 2007.

The parameter type decides what Spring gives you:

- `ProductService`: the **one** matching bean, or an error if there are two.
- `List<ProductService>`: **all** matching beans, in a list.
- `Map<String, ProductService>`: **all** matching beans, with their names as keys.

### Using the factory

```java
// ProductController.java
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductServiceFactory factory;

    public ProductController(ProductServiceFactory factory) {
        this.factory = factory;
    }

    @GetMapping("/products/{type}")
    public List<String> getAll(@PathVariable String type) {
        return factory.get(type).getAllProducts();
    }
}
```

### The whole flow

**At startup, once:**

```
Spring needs ProductController
  → it needs ProductServiceFactory
    → it needs Map<String, ProductService>
      → create AmazonProductService   (name: "amazon")
      → create FlipkartProductService (name: "flipkart")
    → build the map, create the factory
  → create the controller
```

Spring always creates what a class needs before the class itself.

**On every request:**

```
GET /products/amazon
  → controller.getAll("amazon")
  → factory.get("amazon")       a quick map lookup
  → AmazonProductService.getAllProducts()
  → ["Amazon Phone","Amazon Echo"]
```

### Adding a new shop

```java
@Service("myntra")
public class MyntraProductService implements ProductService {
    public List<String> getAllProducts() {
        return List.of("Myntra T-shirt");
    }
}
```

Restart, and `/products/myntra` works. We did not touch the factory or the controller. This follows the **Open/Closed principle**: open to new features, closed to changes in old code.

### A bad type should be the user's fault

`/products/abc` throws `IllegalArgumentException`, which becomes a **500 error** by default. A wrong value from the user should be a **400**. Handle it in one place:

```java
// ErrorResponse.java
public record ErrorResponse(int status, String message) {}
```

```java
// GlobalExceptionHandler.java
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadInput(IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(new ErrorResponse(400, ex.getMessage()));
    }
}
```

Now the response is:

```json
{"status":400,"message":"Unknown type: abc"}
```

`IllegalArgumentException` is an **unchecked** exception, so `get()` does not need `throws` in its signature.

---

## Way 4: Choose from Configuration

Sometimes you want only one implementation, but which one depends on the environment. For example, a fake service on your laptop and the real one on the server.

```java
@Service
@ConditionalOnProperty(name = "product.source", havingValue = "amazon")
public class AmazonProductService implements ProductService { ... }

@Service
@ConditionalOnProperty(name = "product.source", havingValue = "flipkart")
public class FlipkartProductService implements ProductService { ... }
```

```properties
product.source=amazon
```

Only the matching class becomes a bean. There is just one, so a plain `ProductService` works with no extra annotation. `@Profile("dev")` works in a similar way, based on the active profile.

---

## Which Way Should I Use?

- **One is the usual default:** `@Primary`
- **A specific class needs a specific one:** `@Qualifier`
- **The user or request decides:** a `Map` factory
- **The environment or a setting decides:** `@ConditionalOnProperty` or `@Profile`

---

## Common Doubts

**Do I have to write `@Service("amazon")` for the map to work?**
No. Every bean always has a name. Without it, the key is `amazonProductService`. Choosing the name just gives you short keys that match your URL.

**Can I build a `Map<String, String>` this way?**
No. Spring fills the map with **beans**, and plain Strings are not beans. For normal data, create the map yourself.

**How do I test the factory without Spring?**
Pass the map yourself:

```java
var factory = new ProductServiceFactory(Map.of(
        "amazon", new AmazonProductService(),
        "flipkart", new FlipkartProductService()
));
```

The factory does not depend on Spring at all, which makes it easy to test.

---

## Interview Questions

**1. Two beans implement the same interface. What happens?**
The app fails to start, because Spring cannot choose one by type alone.

**2. `@Primary` or `@Qualifier`?**
`@Primary` sets a default. `@Qualifier` picks one by name and wins over `@Primary`.

**3. How do you choose an implementation at runtime?**
Inject `Map<String, Interface>` and look up the key. It is the Factory pattern without if/else.

**4. Where do the map keys come from?**
From the bean names: the value in `@Service("...")`, or the class name with a small first letter.

**5. Why ask for the interface instead of the class?**
So the implementation can be swapped without changing the code that uses it.

---

## One-Minute Revision

- Spring creates your beans and fills every constructor for you.
- One implementation: it just works.
- Two implementations: Spring needs help.
- Default: `@Primary`. By name: `@Qualifier`.
- Per request: a `Map<String, Interface>`, filled by Spring.
- Per environment: `@ConditionalOnProperty` or `@Profile`.

> Spring stores every bean by name. Ask for one and you get one. Ask for a Map and you get them all.
