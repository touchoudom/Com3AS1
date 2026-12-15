package com.example.com3as1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.com3as1.Entities.User;

public interface UserRepo extends JpaRepository<User, Long> {
}