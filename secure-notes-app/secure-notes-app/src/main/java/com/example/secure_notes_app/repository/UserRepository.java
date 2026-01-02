package com.example.secure_notes_app.repository;

import com.example.secure_notes_app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    //Optional<User> findByEmail(String email);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
