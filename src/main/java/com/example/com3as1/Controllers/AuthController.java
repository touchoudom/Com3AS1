package com.example.com3as1.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.com3as1.Dtos.Requests.SigninRequest;
import com.example.com3as1.Dtos.Requests.SignupRequest;
import com.example.com3as1.Dtos.Responses.JwtResponse;
import com.example.com3as1.Services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {

    final private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public JwtResponse signup(@Valid @RequestBody SignupRequest request) {
        return userService.signup(request);
    }

    @PostMapping("/signin")
    public JwtResponse signin(@Valid @RequestBody SigninRequest request) {
        return userService.signin(request);
    }
}