package com.flight.model;

import java.time.LocalDate;

public class Booking {

    private Long bookingId;
    private LocalDate bookingDate;    // the day the booking was made
    private LocalDate journeyDate;    // the day of the flight
    private Integer seats;            // number of passengers
    private Double totalPrice;
    private String status;            // "CONFIRMED" or "CANCELLED"
    private Long flightId;            // which flight (foreign key)
    private Long userId;              // who booked it (foreign key)

}