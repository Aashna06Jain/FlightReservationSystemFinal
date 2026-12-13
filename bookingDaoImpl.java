package com.flight.dao.implementation;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import com.flight.dao.BookingDao;
import com.flight.model.Booking;

@Repository
public class BookingDaoImpl implements BookingDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Long save(Booking booking) {
        // A helper that inserts a row AND gives back the auto-generated ID
        SimpleJdbcInsert insert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("booking")
                .usingGeneratedKeyColumns("booking_id");

        // column name -> value
        Map<String, Object> values = new HashMap<>();
        values.put("booking_date", Date.valueOf(booking.getBookingDate()));
        values.put("journey_date", Date.valueOf(booking.getJourneyDate()));
        values.put("seats", booking.getSeats());
        values.put("total_price", booking.getTotalPrice());
        values.put("status", booking.getStatus());
        values.put("flight_id", booking.getFlightId());
        values.put("user_id", booking.getUserId());

        Number newId = insert.executeAndReturnKey(values);
        return newId.longValue();
    }

    @Override
    public Booking findById(Long bookingId) {
        String sql = "SELECT * FROM booking WHERE booking_id = ?";
        List<Booking> bookings = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Booking.class), bookingId);
        return bookings.isEmpty() ? null : bookings.get(0);
    }
}

    @Override
    public List<Booking> findByUserId(Long userId) {
        String sql = "SELECT b.*, f.flight_number "
                   + "FROM booking b JOIN flight f ON b.flight_id = f.flight_id "
                   + "WHERE b.user_id = ? "
                   + "ORDER BY b.booking_id DESC";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Booking.class), userId);
    }

    @Override
    public void cancelBooking(Long bookingId) {
        String sql = "UPDATE booking SET status = 'CANCELLED' WHERE booking_id = ?";
        jdbcTemplate.update(sql, bookingId);
    }