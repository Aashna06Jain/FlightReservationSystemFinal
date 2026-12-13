    @Override
    public void save(Flight flight) {
        String sql = "INSERT INTO flight (flight_number, source, destination, departure_time, "
                   + "arrival_time, capacity, price_per_seat) VALUES (?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                flight.getFlightNumber(),
                flight.getSource(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getCapacity(),
                flight.getPricePerSeat());
    }

    @Override
    public Flight findByFlightNumber(String flightNumber) {
        String sql = "SELECT * FROM flight WHERE flight_number = ?";
        List<Flight> flights = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Flight.class), flightNumber);
        return flights.isEmpty() ? null : flights.get(0);
    }

    @Override
    public List<FlightJourneySummary> findFlightsWithBookings() {
        // Count only BOOKED tickets, so cancelled ones don't count
        String sql = "SELECT f.flight_number, f.source, f.destination, t.journey_date, "
                   + "COUNT(t.pnr_no) AS total_passengers, "
                   + "COUNT(DISTINCT b.booking_id) AS total_bookings, "
                   + "COUNT(t.pnr_no) * f.price_per_seat AS total_revenue "
                   + "FROM ticket t "
                   + "JOIN booking b ON t.booking_id = b.booking_id "
                   + "JOIN flight f ON b.flight_id = f.flight_id "
                   + "WHERE t.status = 'BOOKED' "
                   + "GROUP BY f.flight_id, f.flight_number, f.source, f.destination, "
                   + "f.price_per_seat, t.journey_date "
                   + "ORDER BY t.journey_date";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(FlightJourneySummary.class));
    }