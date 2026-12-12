package com.flight.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.flight.exception.BookingException;
import com.flight.form.BookingForm;
import com.flight.form.BookingRequest;
import com.flight.form.PassengerForm;
import com.flight.model.Booking;
import com.flight.model.Flight;
import com.flight.model.User;
import com.flight.service.BookingService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ---------- PAGE 1: Booking Form ----------

    // Clicked "Book" on a flight: /booking/5
    @GetMapping("/{flightId}")
    public String showBookingForm(@PathVariable Long flightId, HttpSession session, Model model) {

        // Not logged in? Remember which flight, then go to login
        if (session.getAttribute("loggedInUser") == null) {
            session.setAttribute("pendingFlightId", flightId);
            return "redirect:/login";
        }

        Flight flight = bookingService.getFlight(flightId);
        if (flight == null) {
            return "redirect:/home";
        }

        model.addAttribute("flight", flight);
        model.addAttribute("bookingForm", new BookingForm());
        return "booking-form";
    }

    // Clicked "Book Now"
    @PostMapping("/{flightId}")
    public String submitBookingForm(@PathVariable Long flightId,
                                    @Valid @ModelAttribute("bookingForm") BookingForm bookingForm,
                                    BindingResult result,
                                    HttpSession session,
                                    Model model) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        Flight flight = bookingService.getFlight(flightId);
        model.addAttribute("flight", flight);

        if (result.hasErrors()) {
            return "booking-form";
        }

        // Seat check
        int available = bookingService.getAvailableSeats(flightId, bookingForm.getJourneyDate());
        if (available < bookingForm.getNumberOfPassengers()) {
            model.addAttribute("errorMessage",
                    "Only " + available + " seat(s) available on this date.");
            return "booking-form";
        }

        // Fill the backpack and put it in the session
        BookingRequest request = new BookingRequest();
        request.setFlightId(flightId);
        request.setJourneyDate(bookingForm.getJourneyDate());
        request.setNumberOfPassengers(bookingForm.getNumberOfPassengers());
        session.setAttribute("bookingRequest", request);

        return "redirect:/booking/passenger";
    }

    // ---------- PAGE 2: Add Passenger (repeats) ----------

    @GetMapping("/passenger")
    public String showPassengerForm(HttpSession session, Model model) {
        BookingRequest request = (BookingRequest) session.getAttribute("bookingRequest");
        if (request == null) {
            return "redirect:/home";
        }

        model.addAttribute("passengerForm", new PassengerForm());
        addPassengerNumbers(model, request);
        return "add-passenger";
    }

    @PostMapping("/passenger")
    public String addPassenger(@Valid @ModelAttribute("passengerForm") PassengerForm passengerForm,
                               BindingResult result,
                               HttpSession session,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        BookingRequest request = (BookingRequest) session.getAttribute("bookingRequest");
        if (request == null) {
            return "redirect:/home";
        }

        if (result.hasErrors()) {
            addPassengerNumbers(model, request);
            return "add-passenger";
        }

        // Put this passenger in the backpack
        request.getPassengers().add(passengerForm);

        // More passengers to add? Show the form again
        if (request.getPassengers().size() < request.getNumberOfPassengers()) {
            return "redirect:/booking/passenger";
        }

        // All passengers added: save everything
        User user = (User) session.getAttribute("loggedInUser");
        try {
            Long bookingId = bookingService.createBooking(request, user.getUserId());
            session.removeAttribute("bookingRequest");
            return "redirect:/booking/confirmation/" + bookingId;
        } catch (BookingException e) {
            session.removeAttribute("bookingRequest");
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/booking/" + request.getFlightId();
        }
    }

    // Helper: "Passenger 2 of 3" numbers for the page
    private void addPassengerNumbers(Model model, BookingRequest request) {
        model.addAttribute("passengerNumber", request.getPassengers().size() + 1);
        model.addAttribute("totalPassengers", request.getNumberOfPassengers());
    }

    // ---------- PAGE 3: Confirmation ----------

    @GetMapping("/confirmation/{bookingId}")
    public String showConfirmation(@PathVariable Long bookingId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        Booking booking = bookingService.getBooking(bookingId);

        // Only the owner may see their booking
        if (user == null || booking == null || !booking.getUserId().equals(user.getUserId())) {
            return "redirect:/home";
        }

        model.addAttribute("booking", booking);
        model.addAttribute("flight", bookingService.getFlight(booking.getFlightId()));
        return "booking-confirmation";
    }
}