package com.example.rabc.demo.RepositoryPattern;

import java.util.List;

public interface UserRepository {
    
    public List<String> findUserByLimit(int limit, int offset);
}
