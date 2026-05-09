package com.week_lab07_01.user.service;

import com.week_lab07_01.user.domain.Flight;
import com.week_lab07_01.user.dto.CreateFlightRequest;
import com.week_lab07_01.user.repository.FlightRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight create(CreateFlightRequest request) {
        // Validación de negocio: No puede llegar antes de salir
        if (request.estDepartureTime().isAfter(request.estArrivalTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Departure must be before arrival");
        }

        try {
            Flight flight = new Flight(
                    request.airlineName(),
                    request.flightNumber(),
                    request.estDepartureTime(),
                    request.estArrivalTime(),
                    request.availableSeats()
            );
            return flightRepository.save(flight);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Flight number already exists");
        }
    }

    public Flight getById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found"));
    }

    public List<Flight> search(String flightNumber, String airlineName, OffsetDateTime startDate, OffsetDateTime endDate) {
        // 1. Si hay rango de fechas, priorizamos esa búsqueda
        if (startDate != null && endDate != null) {
            return flightRepository.findByEstDepartureTimeBetween(startDate, endDate);
        }

        // 2. Filtro preciso: Solo buscamos por lo que NO sea nulo/vacío
        if (flightNumber != null && !flightNumber.isBlank()) {
            return flightRepository.findByFlightNumberContainingIgnoreCase(flightNumber);
        }

        if (airlineName != null && !airlineName.isBlank()) {
            return flightRepository.findByAirlineNameContainingIgnoreCase(airlineName);
        }

        // 3. Si no hay parámetros, devolvemos todo
        return flightRepository.findAll();
    }

    public void deleteAll() {
        flightRepository.deleteAll();
    }
}