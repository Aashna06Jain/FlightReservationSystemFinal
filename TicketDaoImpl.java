package com.flight.dao.implementation;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.flight.dao.TicketDao;
import com.flight.model.Ticket;

@Repository
public class TicketDaoImpl implements TicketDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void save(Ticket ticket) {
        String sql = "INSERT INTO ticket (passenger_name, gender, age, journey_date, "
                   + "seat_no, booking_id, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                ticket.getPassengerName(),
                ticket.getGender(),
                ticket.getAge(),
                ticket.getJourneyDate(),
                ticket.getSeatNo(),
                ticket.getBookingId(),
                ticket.getStatus());
    }

    @Override
    public int countBookedSeats(Long flightId, LocalDate journeyDate) {
        // JOIN: tickets don't store flight_id, so we look it up through their booking
        String sql = "SELECT COUNT(*) FROM ticket t "
                   + "JOIN booking b ON t.booking_id = b.booking_id "
                   + "WHERE b.flight_id = ? AND t.journey_date = ? AND t.status = 'BOOKED'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, flightId, journeyDate);
        return count;
    }

    @Override
    public int countAllTickets(Long flightId, LocalDate journeyDate) {
        String sql = "SELECT COUNT(*) FROM ticket t "
                   + "JOIN booking b ON t.booking_id = b.booking_id "
                   + "WHERE b.flight_id = ? AND t.journey_date = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, flightId, journeyDate);
        return count;
    }
}

    @Override
    public List<Ticket> findByBookingId(Long bookingId) {
        String sql = "SELECT * FROM ticket WHERE booking_id = ? ORDER BY pnr_no";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Ticket.class), bookingId);
    }

    @Override
    public Ticket findById(Long pnrNo) {
        String sql = "SELECT * FROM ticket WHERE pnr_no = ?";
        List<Ticket> tickets = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Ticket.class), pnrNo);
        return tickets.isEmpty() ? null : tickets.get(0);
    }

    @Override
    public void cancelTicket(Long pnrNo) {
        String sql = "UPDATE ticket SET status = 'CANCELLED' WHERE pnr_no = ?";
        jdbcTemplate.update(sql, pnrNo);
    }

    @Override
    public void cancelAllTickets(Long bookingId) {
        String sql = "UPDATE ticket SET status = 'CANCELLED' "
                   + "WHERE booking_id = ? AND status = 'BOOKED'";
        jdbcTemplate.update(sql, bookingId);
    }

    @Override
    public int countBookedTickets(Long bookingId) {
        String sql = "SELECT COUNT(*) FROM ticket WHERE booking_id = ? AND status = 'BOOKED'";
        return jdbcTemplate.queryForObject(sql, Integer.class, bookingId);
    }