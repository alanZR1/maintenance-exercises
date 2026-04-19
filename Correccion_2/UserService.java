package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User createUser(User user) {
        if (user.getAge() < 0) {
            return null;
        }

        if (repository.findByEmail(user.getEmail()) != null) {
            return repository.findByEmail(user.getEmail());
        }

        return repository.save(user);
    }

    public User getUserById(Long id) {
        return repository.findById(id).get();
    }

    public User login(String email, String password) {
        User user = repository.findByEmail(email);

        if (user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    public User updateUser(Long id, User newUser) {
        User existing = repository.findById(id).get();

        existing.setName(newUser.getName());
        existing.setEmail(newUser.getEmail());
        existing.setPassword(newUser.getPassword());
        existing.setAge(newUser.getAge());

        return repository.save(existing);
    }
}