package com.flight.model;

import java.time.LocalDate;

public class Ticket {

    private Long pnrNo;
    private String passengerName;
    private String gender;
    private Integer age;
    private LocalDate journeyDate;
    private String seatNo;
    private Long bookingId;           // which booking it belongs to (foreign key)
    private String status;            // "BOOKED" or "CANCELLED"

}