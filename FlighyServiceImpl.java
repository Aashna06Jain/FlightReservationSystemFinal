    @Override
    public boolean addFlight(FlightForm form) {
        String flightNumber = form.getFlightNumber().trim().toUpperCase();

        // Rule: flight number must be unique
        if (flightDao.findByFlightNumber(flightNumber) != null) {
            return false;
        }

        Flight flight = new Flight();
        flight.setFlightNumber(flightNumber);
        flight.setSource(form.getSource().trim());
        flight.setDestination(form.getDestination().trim());
        flight.setDepartureTime(form.getDepartureTime());
        flight.setArrivalTime(form.getArrivalTime());
        flight.setCapacity(form.getCapacity());
        flight.setPricePerSeat(form.getPricePerSeat());

        flightDao.save(flight);
        return true;
    }

    @Override
    public List<FlightJourneySummary> getUpcomingJourneys() {
        List<FlightJourneySummary> upcoming = new ArrayList<>();
        for (FlightJourneySummary j : flightDao.findFlightsWithBookings()) {
            if (!j.getJourneyDate().isBefore(LocalDate.now())) {   // today or later
                upcoming.add(j);
            }
        }
        return upcoming;
    }

    @Override
    public List<FlightJourneySummary> getCompletedJourneys() {
        List<FlightJourneySummary> completed = new ArrayList<>();
        for (FlightJourneySummary j : flightDao.findFlightsWithBookings()) {
            if (j.getJourneyDate().isBefore(LocalDate.now())) {    // before today
                completed.add(j);
            }
        }
        return completed;
    }