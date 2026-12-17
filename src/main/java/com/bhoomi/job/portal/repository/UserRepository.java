package com.bhoomi.job.portal.repository;

import com.bhoomi.job.portal.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();
    private long nextId = 1;

    public User save(User user){
        User saved = new User(
                nextId,
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );
        nextId++;
        users.add(saved);
        return saved;
    }
    public User findByEmail(String email){
        for(User user : users){
            if(user.getEmail().equalsIgnoreCase(email)){
                return user;
            }
        }
        return null;

    }
}
