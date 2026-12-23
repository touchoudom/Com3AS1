package com.example.com3as1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.com3as1.Entities.User;

public interface UserRepo extends JpaRepository<User, Long> {

    public boolean existsByUsername(String username);
    // SELECT u.id FROM User u WHERE u.username = ? LIMIT 1
    public boolean existsByEmail(String email);
    // SELECT u.id FROM User u WHERE u.email = ? LIMIT 1

    public User findByUsernameOrEmail(String username, String email);
    // SELECT * FROM User u WHERE u.username = ? or u.email = ?
}