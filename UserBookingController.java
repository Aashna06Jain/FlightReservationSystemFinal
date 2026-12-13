package com.flight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.flight.exception.BookingException;
import com.flight.model.Booking;
import com.flight.model.Ticket;
import com.flight.model.User;
import com.flight.service.BookingService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user/bookings")
public class UserBookingController {

    @Autowired
    private BookingService bookingService;

    // ---------- MY BOOKINGS: /user/bookings ----------
    @GetMapping
    public String showMyBookings(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");   // interceptor guarantees a user

        List<Booking> bookings = bookingService.getMyBookings(user.getUserId());
        model.addAttribute("bookings", bookings);
        return "my-bookings";
    }

    // ---------- VIEW TICKETS: /user/bookings/20015/tickets ----------
    @GetMapping("/{bookingId}/tickets")
    public String showTickets(@PathVariable("bookingId") Long bookingId,
                              HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        Booking booking = bookingService.getBooking(bookingId);

        // Only the owner may see the tickets
        if (booking == null || !booking.getUserId().equals(user.getUserId())) {
            return "redirect:/user/bookings";
        }

        List<Ticket> tickets = bookingService.getTickets(bookingId);
        model.addAttribute("booking", booking);
        model.addAttribute("flight", bookingService.getFlight(booking.getFlightId()));
        model.addAttribute("tickets", tickets);
        return "view-tickets";
    }

    // ---------- CANCEL WHOLE BOOKING ----------
    @PostMapping("/{bookingId}/cancel")
    public String cancelBooking(@PathVariable("bookingId") Long bookingId,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("loggedInUser");
        try {
            bookingService.cancelBooking(bookingId, user.getUserId());
            redirectAttributes.addFlashAttribute("successMessage",
                    "Booking " + bookingId + " cancelled. Seats have been released.");
        } catch (BookingException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/user/bookings";
    }

    // ---------- CANCEL ONE TICKET ----------
    @PostMapping("/tickets/{pnrNo}/cancel")
    public String cancelTicket(@PathVariable("pnrNo") Long pnrNo,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("loggedInUser");
        try {
            Long bookingId = bookingService.cancelTicket(pnrNo, user.getUserId());
            redirectAttributes.addFlashAttribute("successMessage",
                    "Ticket " + pnrNo + " cancelled. Seat has been released.");
            return "redirect:/user/bookings/" + bookingId + "/tickets";
        } catch (BookingException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/user/bookings";
        }
    }
}