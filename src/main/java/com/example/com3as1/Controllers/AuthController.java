package com.example.com3as1.Controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.com3as1.Dtos.Requests.SignupRequest;
import com.example.com3as1.Entities.User;
import com.example.com3as1.Services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")

public class AuthController {
    final private UserService userService;
    
    public AuthController(UserService userService){
        this.userService = userService;
    };


    @PostMapping("/signup")
    public User signup(@Valid @RequestBody SignupRequest request){
        return userService.signup(request);
    }
}
