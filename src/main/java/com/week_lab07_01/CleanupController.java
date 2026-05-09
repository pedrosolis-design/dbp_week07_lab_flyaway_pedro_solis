package com.week_lab07_01;

import com.week_lab07_01.user.repository.FlightBookingRepository;
import com.week_lab07_01.user.repository.FlightRepository;
import com.week_lab07_01.user.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cleanup")
public class CleanupController {
    private final com.week_lab07_01.user.repository.FlightRepository flightRepo;
    private final com.week_lab07_01.user.repository.UserRepository userRepo;
    private final com.week_lab07_01.user.repository.FlightBookingRepository bookingRepo;

    public CleanupController(FlightRepository flightRepo, UserRepository userRepo, FlightBookingRepository bookingRepo) {
        this.flightRepo = flightRepo;
        this.userRepo = userRepo;
        this.bookingRepo = bookingRepo;
    }

    @DeleteMapping
    public ResponseEntity<Void> cleanup() {
        // EL ORDEN ES VITAL por las llaves foráneas
        bookingRepo.deleteAll();
        flightRepo.deleteAll();
        userRepo.deleteAll();
        return ResponseEntity.noContent().build();
    }
}