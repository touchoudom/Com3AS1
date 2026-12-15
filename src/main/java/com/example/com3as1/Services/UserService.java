package com.example.com3as1.Services;


import org.springframework.stereotype.Service;

import com.example.com3as1.Dtos.Requests.SignupRequest;
import com.example.com3as1.Entities.User;
import com.example.com3as1.Repositories.UserRepo;

@Service
public class UserService {
                  //database //field
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User signup( SignupRequest request) {
        User user = new User(
            request.username(),
            request.email(),
            request.password()
        );
        userRepo.save(user);
        return user;
    }
}