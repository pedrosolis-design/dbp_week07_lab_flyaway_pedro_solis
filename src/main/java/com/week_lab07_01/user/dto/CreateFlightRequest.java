package com.week_lab07_01.user.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.List;

import java.time.OffsetDateTime; // <-- CAMBIADO

public record CreateFlightRequest(
        @JsonAlias("airLineName")
        @NotBlank(message = "Airline name is required")
        String airlineName,

        @NotBlank(message = "Flight number is required")
        @Pattern(regexp = "^[A-Z0-9]{1,6}$", message = "Flight number must contain only A-Z and 0-9, max 6 characters")
        String flightNumber,

        @JsonAlias({"departureTime", "estDepartureTime"})
        @NotNull(message = "Departure time is required")
        OffsetDateTime estDepartureTime, // <-- CAMBIADO

        @JsonAlias({"arrivalTime", "estArrivalTime"})
        @NotNull(message = "Arrival time is required")
        OffsetDateTime estArrivalTime,   // <-- CAMBIADO

        @NotNull(message = "Available seats is required")
        @Min(value = 1, message = "Available seats must be greater than 0")
        Integer availableSeats
)
{
}