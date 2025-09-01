package com.easerailsapplication.backend.repository;


import com.easerailsapplication.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);// we don't need to write mysql query to check if email exists or not
    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);
}

