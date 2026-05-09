package com.week_lab07_01.user.dto;

import com.week_lab07_01.user.domain.FlightBooking;

import java.time.OffsetDateTime;

public record FlightBookingResponse(
        Long id,
        Long flightId,
        Long customerId,
        String customerFirstName,
        String customerLastName,
        OffsetDateTime bookingDate,
        String flightNumber,
        OffsetDateTime estDepartureTime,
        OffsetDateTime estArrivalTime
) {
    public static FlightBookingResponse from(FlightBooking booking) {
        return new FlightBookingResponse(
                booking.getId(),
                booking.getFlight().getId(),
                booking.getCustomer().getId(),
                booking.getCustomerFirstName(),
                booking.getCustomerLastName(),
                booking.getBookingDate(),
                booking.getFlight().getFlightNumber(),
                booking.getFlight().getEstDepartureTime(),
                booking.getFlight().getEstArrivalTime()
        );
    }
}

