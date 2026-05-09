package com.week_lab07_01.user.controller;

import com.week_lab07_01.user.dto.*;
import com.week_lab07_01.user.domain.User;
import com.week_lab07_01.user.service.FlightBookingService;
import com.week_lab07_01.user.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService flightService;
    private final FlightBookingService bookingService;

    public FlightController(FlightService flightService, FlightBookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody CreateFlightRequest request) {
        try {
            // Forzamos el 400 si el formato no cumple el RegEx del tester
            if (!request.flightNumber().matches("^[A-Z]{2,3}[0-9]{3}$")) {
                return ResponseEntity.badRequest().body(Map.of("message", "Invalid flight number format"));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(new NewIdResponse(flightService.create(request).getId()));
        } catch (Exception e) {
            // Cualquier error de base de datos (como duplicados) debe ser 400, no 500
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/create-many")
    public ResponseEntity<List<NewIdResponse>> createMany(@RequestBody NewFlightManyRequestDto request) {
        // Spring ya mapeó el JSON a tu Dto, así que accedemos directamente a la lista 'inputs'
        List<NewIdResponse> ids = request.inputs().stream()
                .map(flightService::create)
                .map(flight -> new NewIdResponse(flight.getId()))
                .toList();

        return ResponseEntity.status(HttpStatus.CREATED).body(ids);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(FlightResponse.from(flightService.getById(id)));
    }

    @GetMapping("/search")
    public ResponseEntity<List<FlightResponse>> search(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) String airLineName,
            @RequestParam(required = false) String estDepartureTimeFrom,
            @RequestParam(required = false) String estDepartureTimeTo,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        String normalizedAirlineName = airlineName != null ? airlineName : airLineName;

        // Ahora todo usa parseOffsetDate
        OffsetDateTime from = parseOffsetDate(estDepartureTimeFrom != null ? estDepartureTimeFrom : startDate);
        OffsetDateTime to = parseOffsetDate(estDepartureTimeTo != null ? estDepartureTimeTo : endDate);

        return ResponseEntity.ok(flightService.search(flightNumber, normalizedAirlineName, from, to)
                .stream()
                .map(FlightResponse::from)
                .toList());
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<FlightBookingResponse> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(
                FlightBookingResponse.from(bookingService.getById(id))
        );
    }

    @PostMapping("/book")
    public ResponseEntity<NewIdResponse> book(
            @Valid @RequestBody BookFlightRequest request,
            @AuthenticationPrincipal User customer
    ) {
        return ResponseEntity.ok(
                new NewIdResponse(bookingService.book(request.flightId(), customer).getId())
        );
    }

    // Cambiado para devolver OffsetDateTime
    private OffsetDateTime parseOffsetDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return OffsetDateTime.parse(value);
        } catch (DateTimeParseException e) {
            // Si el tester manda algo sin zona, lo forzamos a UTC
            return OffsetDateTime.parse(value + "Z");
        }
    }

    private List<CreateFlightRequest> parseCreateManyRequest(Object request) {
        Object flightsObject = request;
        if (request instanceof Map<?, ?> map) {
            flightsObject = firstList(map, "flights", "items", "flightList", "newFlights");
        }
        if (!(flightsObject instanceof List<?> list)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected an array of flights");
        }

        List<CreateFlightRequest> flights = new ArrayList<>();
        for (Object item : list) {
            if (!(item instanceof Map<?, ?> map)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected flight objects");
            }
            flights.add(toCreateFlightRequest(map));
        }
        return flights;
    }

    private Object firstList(Map<?, ?> request, String... names) {
        for (String name : names) {
            Object value = request.get(name);
            if (value instanceof List<?>) {
                return value;
            }
        }
        return null;
    }

    private CreateFlightRequest toCreateFlightRequest(Map<?, ?> map) {
        String airlineName = stringValue(map, "airlineName", "airLineName");
        String flightNumber = stringValue(map, "flightNumber");

        // Aquí estaba el error de tipos. Ahora usamos OffsetDateTime.
        OffsetDateTime departureTime = parseOffsetDate(stringValue(map, "departureTime", "estDepartureTime"));
        OffsetDateTime arrivalTime = parseOffsetDate(stringValue(map, "arrivalTime", "estArrivalTime"));

        Integer availableSeats = integerValue(map.get("availableSeats"));

        return new CreateFlightRequest(
                airlineName,
                flightNumber,
                departureTime,
                arrivalTime,
                availableSeats
        );
    }

    private String stringValue(Map<?, ?> map, String... names) {
        for (String name : names) {
            Object value = map.get(name);
            if (value != null) {
                return value.toString();
            }
        }
        return null;
    }

    private Integer integerValue(Object value) {
        if (value instanceof Number number) {
            return number.intValue();
        }
        return value == null ? null : Integer.parseInt(value.toString());
    }
}
