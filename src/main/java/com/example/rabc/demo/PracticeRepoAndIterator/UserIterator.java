package com.example.rabc.demo.PracticeRepoAndIterator;

import java.util.List;

public class UserIterator implements IteratorInterface<List<String>>{

    UserRepositoryInterface userRepository;

    int limit;
    int offset = 0;
    List<String> currentList;


    UserIterator(UserRepositoryInterface userRepository , int limit){
        this.userRepository = userRepository;
        this.limit = limit;
        currentList = userRepository.getUsers(limit, offset);
    }

    public boolean hasNext(){
        return !currentList.isEmpty();
    }

    public List<String> next(){
        this.offset = offset + limit;
        List<String> result = currentList;
        this.currentList = this.userRepository.getUsers(limit, offset);
        return result;
    }
}
