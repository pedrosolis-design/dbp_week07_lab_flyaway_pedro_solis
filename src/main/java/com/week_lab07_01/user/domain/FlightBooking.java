package com.week_lab07_01.user.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
public class FlightBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Flight flight;

    @ManyToOne(optional = false)
    private User customer;

    @Column(nullable = false)
    private String customerFirstName;

    @Column(nullable = false)
    private String customerLastName;

    @Column(nullable = false)
    private OffsetDateTime bookingDate;

    public FlightBooking() {
    }

    public FlightBooking(Flight flight, User customer, OffsetDateTime bookingDate) {
        this.flight = flight;
        this.customer = customer;
        this.customerFirstName = customer.getFirstName();
        this.customerLastName = customer.getLastName();
        this.bookingDate = bookingDate;
    }
}
