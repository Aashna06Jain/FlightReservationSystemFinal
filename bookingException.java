package com.flight.exception;

// Our own error type for booking problems (e.g. not enough seats)
public class BookingException extends RuntimeException {

    public BookingException(String message) {
        super(message);
    }
}