package com.week_lab07_01.user.dto;

import jakarta.validation.constraints.NotNull;

public record BookFlightRequest(
        @NotNull(message = "Flight ID is required")
        Long flightId
) {
}
