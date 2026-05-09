package com.week_lab07_01.user.dto;

import com.week_lab07_01.user.domain.Flight;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

public record FlightResponse(
        Long id,
        String airlineName,
        String flightNumber,
        OffsetDateTime estDepartureTime,
        OffsetDateTime estArrivalTime,
        Integer availableSeats
) {
    public static FlightResponse from(Flight flight) {
        return new FlightResponse(
                flight.getId(),
                flight.getAirlineName(),
                flight.getFlightNumber(),
                flight.getEstDepartureTime(),
                flight.getEstArrivalTime(),
                flight.getAvailableSeats()
        );
    }
}
