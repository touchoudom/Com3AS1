package com.example.com3as1.Services;

import java.util.Map;
import java.util.HashMap;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.com3as1.Dtos.Requests.SigninRequest;
import com.example.com3as1.Dtos.Requests.SignupRequest;
import com.example.com3as1.Dtos.Responses.JwtResponse;
import com.example.com3as1.Entities.User;
import com.example.com3as1.Exceptions.ValidationException;
import com.example.com3as1.Repositories.UserRepo;

@Service
public class UserService {
    final private UserRepo userRepo;
    final private BCryptPasswordEncoder passwordEncoder;
    final private JwtService jwtService;

    public UserService(UserRepo userRepo, JwtService jwtService) {
        this.userRepo = userRepo;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.jwtService = jwtService;
    }

    public JwtResponse signup(SignupRequest request) {
        Map<String, String> errors = new HashMap<>();
        if(!request.isPasswordConfirmed()){
            errors.put("password", "Passwords do not match");
        }
        if(userRepo.existsByUsername(request.username())){
            errors.put("username", "Username already exists");
        }
        if(userRepo.existsByEmail(request.email())){
            errors.put("email", "Email already exists");
        }
        if(!errors.isEmpty()){
            throw new ValidationException("Validation failed", errors);
        }

        User user = new User(
            request.username(), 
            request.email(), 
            this.passwordEncoder.encode(request.password())
        );
        userRepo.save(user);

        String token = this.jwtService.generateToken(user);

        return new JwtResponse(token);
    }

    public JwtResponse signin(SigninRequest request) {

        User user = userRepo.findByUsernameOrEmail(
            request.usernameOrEmail(), 
            request.usernameOrEmail()
        );
         // Same message for both cases, so attackers can't tell which accounts exist
        if ( user == null || !passwordEncoder.matches( request.password(), user.getPassword() ) ) {
            throw new ValidationException("Validation failed",
                Map.of("usernameOrEmail", "Invalid username/email or password"));
        }

        return new JwtResponse(jwtService.generateToken(user));
        }
}
    
