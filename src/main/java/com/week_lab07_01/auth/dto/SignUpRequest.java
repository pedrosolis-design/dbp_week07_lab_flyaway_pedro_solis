package com.week_lab07_01.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SignUpRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,

        @NotBlank(message = "First name is required")
        @Pattern(regexp = "^(?=.*[A-Z]).+$", message = "First name must contain at least one uppercase letter")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Pattern(regexp = "^(?=.*[A-Z]).+$", message = "Last name must contain at least one uppercase letter")
        String lastName,

        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[A-Za-z])(?=.*\\d).{8,}$",
                message = "Password must have at least 8 characters, 1 letter and 1 number"
        )
        String password
) {
}
