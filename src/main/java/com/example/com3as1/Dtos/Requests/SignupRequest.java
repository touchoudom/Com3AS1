package com.example.com3as1.Dtos.Requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(
    @NotBlank(message = "Username cannot be blank")
    @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
    String username,

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    @Size(min = 3, max = 50, message = "Email must be between 3 and 50 characters")
    String email,

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 6, max = 18, message = "Password must be between 6 and 18 characters")
    String password,

    @NotBlank(message = "Confirm Password cannot be blank")
    String confirmPassword
) {
    public boolean isPasswordConfirmed() {
        return password != null && password.equals(confirmPassword);
    }
}