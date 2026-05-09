package com.week_lab07_01.user.service;

import com.week_lab07_01.user.domain.Flight;
import com.week_lab07_01.user.domain.FlightBooking;
import com.week_lab07_01.user.domain.User;
import com.week_lab07_01.user.events.FlightBookedEvent;
import com.week_lab07_01.user.repository.FlightBookingRepository;
import com.week_lab07_01.user.repository.FlightRepository;
import jakarta.transaction.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Service
public class FlightBookingService {
    private final FlightBookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final ApplicationEventPublisher eventPublisher;

    public FlightBookingService(
            FlightBookingRepository bookingRepository,
            FlightRepository flightRepository,
            ApplicationEventPublisher eventPublisher
    ) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public FlightBooking book(Long flightId, User customer) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found"));

        // 1. Definir la fecha actual correctamente
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);

        // 2. Validar que el vuelo no sea en el pasado (Nice-to-have del tester)
        if (!flight.getEstDepartureTime().isAfter(now)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot book past or in-transit flights");
        }

        // 3. Validar disponibilidad de asientos (Must-have)
        if (flight.getAvailableSeats() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No seats available");
        }

        // 4. Validar conflicto de horarios (Nice-to-have)
        // OJO: Si tus entidades usan OffsetDateTime, el repositorio debe recibir OffsetDateTime, no LocalDateTime
        boolean hasConflict = !bookingRepository
                .findByCustomerAndFlight_EstDepartureTimeLessThanAndFlight_EstArrivalTimeGreaterThan(
                        customer,
                        flight.getEstArrivalTime(), // Quité el .toLocalDateTime()
                        flight.getEstDepartureTime() // Quité el .toLocalDateTime()
                )
                .isEmpty();

        if (hasConflict) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer has a booking time conflict");
        }

        // 5. Actualizar asientos y guardar
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight); // Es buena práctica guardar el padre antes o dejar que JPA haga el flush

        FlightBooking booking = new FlightBooking(flight, customer, now);
        FlightBooking savedBooking = bookingRepository.save(booking);

        // 6. Publicar evento para el Email
        eventPublisher.publishEvent(new FlightBookedEvent(savedBooking));

        return savedBooking;
    }

    public FlightBooking getById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
    }
}