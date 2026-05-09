package com.week_lab07_01.user.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String airlineName;

    @Column(nullable = false, unique = true, length = 6)
    private String flightNumber;

    @Column(nullable = false)
    private OffsetDateTime estDepartureTime;

    @Column(nullable = false)
    private OffsetDateTime estArrivalTime;

    @Column(nullable = false)
    private Integer availableSeats;

    public Flight() {
    }

    public Flight(
            String airlineName,
            String flightNumber,
            OffsetDateTime departureTime,
            OffsetDateTime arrivalTime,
            Integer availableSeats
    ) {
        this.airlineName = airlineName;
        this.flightNumber = flightNumber;
        this.estDepartureTime = departureTime;
        this.estArrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
    }
}
