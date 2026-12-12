package com.flight.form;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingRequest {

    private Long flightId;
    private LocalDate journeyDate;
    private Integer numberOfPassengers;

    // Passengers get added here one by one
    private List<PassengerForm> passengers = new ArrayList<>();

}