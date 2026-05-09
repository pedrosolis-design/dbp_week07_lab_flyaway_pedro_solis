package com.week_lab07_01.user.repository;

import com.week_lab07_01.user.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    // Asegúrate de que los nombres coincidan exactamente con "estDepartureTime" y "estArrivalTime"
    List<Flight> findByEstDepartureTimeBetween(OffsetDateTime start, OffsetDateTime end);

    List<Flight> findByFlightNumberContainingIgnoreCase(String flightNumber);

    List<Flight> findByAirlineNameContainingIgnoreCase(String airlineName);
}
