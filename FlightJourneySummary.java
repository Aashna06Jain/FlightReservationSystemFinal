package com.flight.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FlightJourneySummary {

    private String flightNumber;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private Integer totalPassengers;
    private Integer totalBookings;
    private Double totalRevenue;

    // Not stored anywhere: calculated from today's date
    public long getDaysUntilJourney() {
        return ChronoUnit.DAYS.between(LocalDate.now(), journeyDate);
    }

}