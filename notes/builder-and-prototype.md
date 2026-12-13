# Builder and Prototype Patterns in Java, Explained Simply

Two design patterns, from the first problem to interview questions, with code you can run.

When a program is small, almost any code works. When it grows, classes become hard to read and easy to break. **Design patterns** are well-known solutions to problems that programmers keep running into.

This article covers two patterns about **creating objects**:

- **Builder:** create a complicated object step by step.
- **Prototype:** create a new object by copying an existing one.

You only need to know what a class, an object and a constructor are.

---

## Part 1: The Builder Pattern

### The idea in real life

Think about ordering a burger. You say: "Add cheese. No onions. Extra sauce. Done." You choose only what you want, in any order, and the kitchen makes the burger when you say "done".

That is the Builder pattern. Now let us see why we need it.

### The problem

We want a `User` class with a first name, last name, age, email and password. We also have a rule: **the first name cannot be empty.**

### Attempt 1: Public fields

```java
class User {
    public String firstName;
    public int age;
}

User u = new User();
u.firstName = "";   // nobody stops this
```

**Problem:** anyone can put anything in the fields, so we cannot enforce our rule.

### Attempt 2: Private fields with setters

```java
class User {
    private String firstName;

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("firstName is required");
        }
        this.firstName = firstName;
    }
}

User u = new User();   // already exists, but has no name
u.setFirstName("Aditya");
```

This is better, because the setter checks the value.

**Problem:** the object exists *before* it is valid. If someone forgets to call the setter, we have a broken user in our program.

### Attempt 3: One big constructor

Let us check everything in the constructor. If a check fails, no object is created.

```java
User u = new User("Aditya", "Singh", 21, "adi@example.com", "secret");
```

Invalid users are now impossible, but we get new problems:

- **Order matters.** Swap the email and password by mistake and Java will not complain, because both are Strings.
- **It is hard to read.** What does `21` mean? You must open the class to find out.
- **Optional values are ugly.** You end up writing `new User("Aditya", null, 0, null, null)`.
- **Adding a field hurts.** Every place that calls the constructor may need to change.

### Attempt 4: Many constructors

Could we write one constructor for each combination? With `n` optional fields there are `2^n` combinations. For 5 fields, that is 32 constructors.

It is not even always possible:

```java
User(String firstName, String email) { }
User(String firstName, String password) { }   // compile error
```

Java sees both as `User(String, String)`, so it cannot tell them apart.

### The solution: a Builder

What we really want is to give values **by name**, in **any order**, and create the object only when we are ready.

So we use a helper class called `Builder`. It collects the values first, then creates the `User`.

```java
// User.java
public class User {
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String email;
    private final String password;

    // private: only the Builder can call this
    private User(Builder b) {
        this.firstName = b.firstName;
        this.lastName = b.lastName;
        this.age = b.age;
        this.email = b.email;
        this.password = b.password;
    }

    public String getFirstName() { return firstName; }
    public int getAge() { return age; }

    public static class Builder {
        private String firstName;
        private String lastName;
        private int age;
        private String email;
        private String password;

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder age(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("age cannot be negative");
            }
            this.age = age;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public User build() {
            if (firstName == null || firstName.isBlank()) {
                throw new IllegalArgumentException("firstName is required");
            }
            if (email != null && password == null) {
                throw new IllegalArgumentException("email needs a password");
            }
            return new User(this);
        }
    }
}
```

Using it:

```java
// BuilderDemo.java
public class BuilderDemo {
    public static void main(String[] args) {
        User user = new User.Builder()
                .age(21)
                .firstName("Aditya")
                .email("adi@example.com")
                .password("secret")
                .build();

        System.out.println(user.getFirstName() + ", " + user.getAge());

        try {
            new User.Builder().age(21).build();   // forgot the name
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

Output:

```
Aditya, 21
Error: firstName is required
```

We skipped `lastName`, put `age` first, and can still read every value easily.

### How it works, piece by piece

**Why does each method `return this`?** `this` is the current builder. Returning it lets us call the next method on the same builder: `.age(21).firstName("Aditya")`. This is called **method chaining**.

**Why is the `User` constructor private?** So nobody can skip the builder and its checks. The builder can still call it because it is written inside `User`.

**Why is `Builder` static?** A non-static inner class needs an existing `User` object first. But we need the builder to *create* the user! `static` removes that requirement.

**Why are the `User` fields `final`?** Once built, the user cannot change. This is called an **immutable** object. It is safer, because no other code can modify it by surprise.

### Where should the checks go?

This is a common mistake. Suppose we check the first name only inside `firstName(...)`. If the caller never calls that method, the check never runs!

- **Check a single value** (age is not negative): in its own method is fine.
- **Check required values:** in `build()`.
- **Check values together** (email needs a password): in `build()`, because only then do we have all of them.

### When to use Builder

**Use it when** a class has many fields, several are optional, or values must be checked together before creation.

**Skip it when** a class has two or three required fields. `new Point(3, 5)` is perfectly clear.

**The cost:** more code, since the fields are written twice. In real projects, Lombok's `@Builder` annotation can generate the builder for you, but you must add your own validation.

You may have already used this style in Java: `HttpRequest.newBuilder()` works the same way.

---

## Part 2: The Prototype Pattern

### The idea in real life

You have a filled form and need another one that is almost the same. You do not write it all again. You **photocopy** it and change one line.

That is the Prototype pattern: make a new object by copying an existing one.

### This is not a copy

```java
Student b = a;
```

There is still only **one** student here. `a` and `b` are two names for the same object, so a change through `b` is also visible through `a`.

### Copy constructor

A **copy constructor** takes an object of the same class and copies its fields into a new object.

```java
// Student.java
import java.util.ArrayList;
import java.util.List;

public class Student {
    String name;
    List<Integer> marks;

    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>(List.of(1, 2, 3));
    }

    // copy constructor
    public Student(Student other) {
        this.name = other.name;
        this.marks = other.marks;   // there is a bug here
    }
}
```

Let us test it:

```java
// CopyDemo.java
public class CopyDemo {
    public static void main(String[] args) {
        Student a = new Student("Adi");
        Student b = new Student(a);

        b.marks.add(4);   // change only the copy

        System.out.println("a: " + a.marks);
        System.out.println("b: " + b.marks);
    }
}
```

Output:

```
a: [1, 2, 3, 4]
b: [1, 2, 3, 4]
```

We changed only `b`, but `a` changed too! Why?

### Shallow copy and deep copy

The variable `marks` does not hold the list itself. It holds the **address** of the list. We copied the address, so both students share one list.

It is like sharing a link to an online document. Two people have the link, but there is only one document.

- **Shallow copy:** copies the address. Both objects share the inner object.
- **Deep copy:** creates a new inner object too. Nothing that can change is shared.

The fix is one line:

```java
this.marks = new ArrayList<>(other.marks);
```

Output now:

```
a: [1, 2, 3]
b: [1, 2, 3, 4]
```

**What about the `name` field?** Sharing it is safe, because a String can never be changed after it is created. The same is true for `Integer`.

**Be careful:** `new ArrayList<>(list)` makes a new list, but the items inside are still shared. That is fine for Integers. For a list of changeable objects, such as `Address`, you must copy each item too.

### The bigger problem: which class do we copy?

Copy constructors work well until we have child classes. Suppose we have a normal `Email`, and a `PremiumEmail` that adds `cc` and `bcc`.

```java
static void resend(Email email) {
    Email copy = new Email(email);
}
```

This method accepts both types. But if we pass a `PremiumEmail`, we still get a plain `Email` back. The `cc` and `bcc` are silently lost, because we wrote `new Email`.

We could check the type ourselves:

```java
Email copy;
if (email instanceof PremiumEmail p) {
    copy = new PremiumEmail(p);
} else {
    copy = new Email(email);
}
```

It works, but every new type of email needs another `if`, everywhere we copy. Forget one, and data is lost again.

### The solution: let the object copy itself

We do not know the exact class, but **the object does**. So we ask the object to make the copy.

```java
// Copyable.java
public interface Copyable<T> {
    T copy();
}
```

`T` is a placeholder for a type. `Copyable<Email>` means that `copy()` returns an `Email`.

```java
// Email.java
public class Email implements Copyable<Email> {
    private final String sender;
    private final String receiver;
    private final String subject;
    private final String body;

    public Email(String sender, String receiver, String subject, String body) {
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.body = body;
    }

    public Email(Email other) {
        this.sender = other.sender;
        this.receiver = other.receiver;
        this.subject = other.subject;
        this.body = other.body;
    }

    @Override
    public Email copy() {
        return new Email(this);
    }
}
```

```java
// PremiumEmail.java
public class PremiumEmail extends Email {
    private final String cc;
    private final String bcc;

    public PremiumEmail(String sender, String receiver, String subject,
                        String body, String cc, String bcc) {
        super(sender, receiver, subject, body);
        this.cc = cc;
        this.bcc = bcc;
    }

    public PremiumEmail(PremiumEmail other) {
        super(other);   // copy the parent's fields
        this.cc = other.cc;
        this.bcc = other.bcc;
    }

    @Override
    public PremiumEmail copy() {
        return new PremiumEmail(this);
    }
}
```

Now compare both ways:

```java
// PrototypeDemo.java
public class PrototypeDemo {
    public static void main(String[] args) {
        Email email = new PremiumEmail(
                "Adi", "Cosmo", "Greeting", "Hi Cosmo", "Sam", "Riya");

        Email first = new Email(email);
        Email second = email.copy();

        System.out.println("Constructor: " + first.getClass().getSimpleName());
        System.out.println("copy():      " + second.getClass().getSimpleName());
    }
}
```

Output:

```
Constructor: Email
copy():      PremiumEmail
```

### Why does this work?

The variable type is `Email`, but the real object is a `PremiumEmail`. When we call an overridden method, Java looks at the **real object** and runs its version. This is called **polymorphism**.

Constructors cannot be overridden, but methods can. That is why we need `copy()`.

Notice that `copy()` still uses the copy constructor inside. They are a team:

- **The copy constructor** knows *how* to copy the fields.
- **The `copy()` method** picks *which class* to create.

### When to use Prototype

**Use it when** you must copy objects without knowing their exact class, when creating an object from zero is slow, or when you need many objects that are almost the same.

**Skip it when** you have one simple class with no child classes. A copy constructor is enough. If an object can never change, you can often share it and not copy at all.

**The cost:** every child class must remember to override `copy()`, and deep copying can be tricky when objects contain other objects.

---

## Part 3: Going Deeper

### Why not use Java's clone()?

Java has a built-in `clone()` method, but many developers avoid it:

- It makes a **shallow** copy by default.
- It creates the object **without calling a constructor**, so checks written there are skipped.
- The `Cloneable` interface does not contain a `clone()` method, which is confusing.
- It does not work well with `final` fields that need a deep copy.

Your own `copy()` method with a copy constructor is clearer.

### Prototype registry

Sometimes we keep a few ready-made objects and copy them when needed, like templates:

```java
Map<String, Email> templates = new HashMap<>();
templates.put("welcome", new Email("Team", "", "Welcome!", "Glad you joined"));

Email email = templates.get("welcome").copy();
```

This is called a **prototype registry**.

### Using both patterns together

How do you change one value of an immutable object? Copy its values into a builder, change one, and build again. This method is often called `toBuilder()`:

```java
User older = user.toBuilder().age(22).build();
```

The original user stays the same. Lombok can generate this with `@Builder(toBuilder = true)`.

---

## Interview Questions

**1. What type of patterns are Builder and Prototype?**
Both are **creational** patterns, which means they deal with creating objects.

**2. What problem does Builder solve?**
Long constructors with many optional values. It makes creation readable and allows checks before the object exists.

**3. Why does each builder method return `this`?**
To allow method chaining.

**4. Why is the Builder a static nested class?**
So we can create it without already having an object of the outer class.

**5. Where do you check required fields?**
In `build()`, because a method the caller never calls cannot check anything.

**6. Builder or Factory?**
A Factory decides **which** object to create, usually in one call. A Builder decides **how** to put together one complicated object, step by step.

**7. What is the difference between shallow and deep copy?**
A shallow copy shares the inner objects. A deep copy creates new ones.

**8. Why use `copy()` if we have a copy constructor?**
With a constructor, the caller must name the class. With `copy()`, the object picks its own class through polymorphism.

**9. Is Spring's "prototype" scope the same as this pattern?**
No. Spring creates a **new** bean each time you ask for one. It does not copy an existing object.

---

## One-Minute Revision

**Builder**

- Problem: big, confusing constructors.
- Solution: collect values by name, then call `build()`.
- Remember: private constructor, static Builder, `return this`, checks in `build()`.
- Real life: ordering a burger.

**Prototype**

- Problem: copying an object without knowing its exact class.
- Solution: the object copies itself with `copy()`.
- Remember: copy constructor inside, override in every child, watch for shallow copies.
- Real life: photocopying a form.

If you remember one line for each, make it these:

> Builder: "Tell me what you want, and I will build it when you are ready."

> Prototype: "Do not build me from zero. Ask me to copy myself."
