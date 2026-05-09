package com.week_lab07_01.user.repository;

import com.week_lab07_01.user.domain.FlightBooking;
import com.week_lab07_01.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

public interface FlightBookingRepository extends JpaRepository<FlightBooking, Long> {
    List<FlightBooking> findByCustomerAndFlight_EstDepartureTimeLessThanAndFlight_EstArrivalTimeGreaterThan(
            User customer,
            OffsetDateTime arrivalTime,
            OffsetDateTime departureTime
    );
}
