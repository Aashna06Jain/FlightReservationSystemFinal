package com.flight.service.implementation;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flight.dao.BookingDao;
import com.flight.dao.FlightDao;
import com.flight.dao.TicketDao;
import com.flight.exception.BookingException;
import com.flight.form.BookingRequest;
import com.flight.form.PassengerForm;
import com.flight.model.Booking;
import com.flight.model.Flight;
import com.flight.model.Ticket;
import com.flight.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private FlightDao flightDao;

    @Autowired
    private BookingDao bookingDao;

    @Autowired
    private TicketDao ticketDao;

    @Override
    public Flight getFlight(Long flightId) {
        return flightDao.findById(flightId);
    }

    @Override
    public int getAvailableSeats(Long flightId, LocalDate journeyDate) {
        Flight flight = flightDao.findById(flightId);
        int booked = ticketDao.countBookedSeats(flightId, journeyDate);
        return flight.getCapacity() - booked;
    }

    @Override
    @Transactional   // ALL saves succeed together, or NONE are kept
    public Long createBooking(BookingRequest request, Long userId) {

        Flight flight = flightDao.findById(request.getFlightId());
        int passengers = request.getNumberOfPassengers();

        // Check seats again: someone else may have booked while this user typed names
        int available = getAvailableSeats(request.getFlightId(), request.getJourneyDate());
        if (available < passengers) {
            throw new BookingException("Sorry, only " + available
                    + " seat(s) are left now. Please try again.");
        }

        // 1. Save the booking (the receipt)
        Booking booking = new Booking();
        booking.setBookingDate(LocalDate.now());
        booking.setJourneyDate(request.getJourneyDate());
        booking.setSeats(passengers);
        booking.setTotalPrice(passengers * flight.getPricePerSeat());
        booking.setStatus("CONFIRMED");
        booking.setFlightId(request.getFlightId());
        booking.setUserId(userId);

        Long bookingId = bookingDao.save(booking);

        // 2. Save one ticket per passenger, with seat numbers S1, S2, S3...
        int seatCounter = ticketDao.countAllTickets(request.getFlightId(), request.getJourneyDate());

        for (PassengerForm p : request.getPassengers()) {
            seatCounter++;

            Ticket ticket = new Ticket();
            ticket.setPassengerName(p.getPassengerName());
            ticket.setAge(p.getAge());
            ticket.setGender(p.getGender());
            ticket.setJourneyDate(request.getJourneyDate());
            ticket.setSeatNo("S" + seatCounter);
            ticket.setBookingId(bookingId);
            ticket.setStatus("BOOKED");

            ticketDao.save(ticket);
        }

        return bookingId;
    }

    @Override
    public Booking getBooking(Long bookingId) {
        return bookingDao.findById(bookingId);
    }
}