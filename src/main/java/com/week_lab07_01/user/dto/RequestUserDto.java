package com.week_lab07_01.user.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class RequestUserDto {
    @Email
    private String username;

    @Email
    private String email;

    @NotEmpty
    @NotNull
    @Pattern(regexp = "^[A-Z].+")
    private String firstName;

    @NotEmpty
    @NotNull
    @Pattern(regexp = "^[A-Z].+")
    private String lastName;


    @NotEmpty
    @NotNull
    @Length(min = 8)
    private String password;

}
