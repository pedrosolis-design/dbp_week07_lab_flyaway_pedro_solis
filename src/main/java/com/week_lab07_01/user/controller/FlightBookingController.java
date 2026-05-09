package com.week_lab07_01.user.controller;

import com.week_lab07_01.user.dto.FlightBookingResponse;
import com.week_lab07_01.user.service.FlightBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flight/book")
public class FlightBookingController {
    private final FlightBookingService bookingService;

    public FlightBookingController(FlightBookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightBookingResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(FlightBookingResponse.from(bookingService.getById(id)));
    }
}
