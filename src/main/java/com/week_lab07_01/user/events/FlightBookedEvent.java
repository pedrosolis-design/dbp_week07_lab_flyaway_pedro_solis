package com.week_lab07_01.user.events;

import com.week_lab07_01.user.domain.FlightBooking;
import lombok.Getter;
import java.time.OffsetDateTime;

@Getter
public class FlightBookedEvent {

    private final FlightBooking booking; // Agregamos el objeto para el Listener
    private final Long bookingId;
    private final String firstName;
    private final String lastName;
    private final String flightNumber;
    private final OffsetDateTime departureTime;
    private final OffsetDateTime arrivalTime;
    private final OffsetDateTime bookingDate;

    public FlightBookedEvent(FlightBooking booking) {
        this.booking = booking; // Guardamos la referencia completa
        this.bookingId = booking.getId();
        this.firstName = booking.getCustomerFirstName();
        this.lastName = booking.getCustomerLastName();
        this.flightNumber = booking.getFlight().getFlightNumber();

        // Asegúrate de que en las entidades Flight y FlightBooking estos campos sean OffsetDateTime
        this.departureTime = booking.getFlight().getEstDepartureTime();
        this.arrivalTime = booking.getFlight().getEstArrivalTime();
        this.bookingDate = booking.getBookingDate();
    }

    // Este método es CRÍTICO para que el Listener haga: event.booking()
    public FlightBooking booking() {
        return this.booking;
    }
}