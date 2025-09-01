package com.easerailsapplication.backend.service;

import com.easerailsapplication.backend.model.User;
import com.easerailsapplication.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        if (repo.existsByUsername(user.getUsername()))
            throw new IllegalArgumentException("Username already taken");
        if (repo.existsByEmail(user.getEmail()))
            throw new IllegalArgumentException("Email already registered");
        // TODO (later): hash password with BCrypt
        return repo.save(user);
    }

    public Optional<User> login(String username, String password) { // this will avoid null pointer exception
        // lets say db returns null if user not found
        return repo.findByUsername(username)
                .filter(u -> u.getPassword().equals(password)); // plain text for v1 (no hashing)
    }

    public Optional<User> getByUsername(String username) {
        return repo.findByUsername(username);
    }

    public List<User> getAll() {
        return repo.findAll();
    }
}

        
