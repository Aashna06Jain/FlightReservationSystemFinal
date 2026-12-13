package com.flight.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.flight.form.FlightForm;
import com.flight.model.FlightJourneySummary;
import com.flight.service.FlightService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/flights")
public class AdminFlightController {

    @Autowired
    private FlightService flightService;

    // ---------- ADD FLIGHT ----------

    // Show the empty form: /admin/flights/add
    @GetMapping("/add")
    public String showAddFlightForm(Model model) {
        model.addAttribute("flightForm", new FlightForm());
        return "add-flight";
    }

    // "Add Flight" button clicked
    @PostMapping("/add")
    public String addFlight(@Valid @ModelAttribute("flightForm") FlightForm flightForm,
                            BindingResult result,
                            RedirectAttributes redirectAttributes) {

        // Extra rule: source and destination can't be the same city
        if (flightForm.getSource() != null && flightForm.getDestination() != null
                && flightForm.getSource().trim().equalsIgnoreCase(flightForm.getDestination().trim())) {
            result.rejectValue("destination", "same", "Destination must be different from source");
        }

        // 1. Validation failed
        if (result.hasErrors()) {
            return "add-flight";
        }

        // 2. Flight number must be unique
        boolean added = flightService.addFlight(flightForm);
        if (!added) {
            result.rejectValue("flightNumber", "duplicate", "This flight number already exists");
            return "add-flight";
        }

        // 3. Success: show an empty form again with a green message
        redirectAttributes.addFlashAttribute("successMessage",
                "Flight " + flightForm.getFlightNumber().toUpperCase() + " added successfully!");
        return "redirect:/admin/flights/add";
    }

    // ---------- VIEW FLIGHTS ----------

    // /admin/flights?tab=upcoming  or  /admin/flights?tab=completed
    @GetMapping
    public String viewFlights(@RequestParam(value = "tab", defaultValue = "upcoming") String tab,
                              Model model) {

        List<FlightJourneySummary> upcoming = flightService.getUpcomingJourneys();
        List<FlightJourneySummary> completed = flightService.getCompletedJourneys();

        model.addAttribute("upcoming", upcoming);
        model.addAttribute("completed", completed);
        model.addAttribute("tab", tab);
        model.addAttribute("today", LocalDate.now());
        return "view-flights";
    }
}