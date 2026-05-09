package com.week_lab07_01.user.dto;

import com.week_lab07_01.user.domain.User;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
    }
}
