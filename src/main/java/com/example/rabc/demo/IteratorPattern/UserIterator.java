package com.example.rabc.demo.IteratorPattern;

import java.util.List;
import com.example.rabc.demo.RepositoryPattern.UserRepository;

public class UserIterator implements Iterator<List<String>> {

    private final UserRepository userRepository;
    private int limit = 10;
    private int offset = 0;
    private List<String> current;

    public UserIterator(UserRepository userRepository, int limit) {
        this.userRepository = userRepository;
        this.limit = limit;
        this.current = userRepository.findUserByLimit(limit, offset);
    }

    public boolean hasNext() {
        return !(current.size() == 0);
    }

    public List<String> next() {
        this.offset = offset+limit;
        List<String> result = this.current;
        this.current = this.userRepository.findUserByLimit(limit, offset);

        return result;
    }
}
