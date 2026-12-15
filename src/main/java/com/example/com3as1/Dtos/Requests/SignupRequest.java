package com.example.com3as1.Dtos.Requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record SignupRequest(
    @NotBlank(message = "Username connot be blank")
    @Size(min=3, max=20, message ="Username must be between 3 and 20 characters")
    String username,

    @NotBlank(message="Email cannot be blank")
    @Email(message="Email should be valid")
    @Size(min=3, max=50, message="Email must be between 6 and 50 charactors")
    String email,

    @NotBlank(message="Confirm password cannot be blank")
    String password
) {
} 
