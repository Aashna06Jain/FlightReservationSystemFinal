package com.flight.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flight.form.LoginForm;
import com.flight.model.User;
import com.flight.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    // Show the empty login form
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    // Handle the Login button
    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("loginForm") LoginForm loginForm,
                        BindingResult result,
                        HttpSession session,
                        Model model) {

        // 1. Validation failed
        if (result.hasErrors()) {
            return "login";
        }

        // 2. Ask the brain to check email + password
        User user = userService.login(loginForm);
        if (user == null) {
            model.addAttribute("errorMessage", "Invalid email or password");
            return "login";
        }

        // 3. Success: put the user in the session (the locker)
        session.setAttribute("loggedInUser", user);

        // 4. Send Admins and Users to different dashboards
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin/dashboard";
        }
        return "redirect:/user/dashboard";
    }

    // Logout: destroy the locker
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/home";
    }
}