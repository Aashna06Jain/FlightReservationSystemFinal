package com.flight.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import com.flight.model.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String contextPath = request.getContextPath();          // "/flight-reservation"
        String path = request.getRequestURI().substring(contextPath.length());  // e.g. "/admin/flights"

        // Who is logged in? (false = don't create a new session if there is none)
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("loggedInUser");

        // Rule 1: nobody logged in → go to login
        if (user == null) {
            response.sendRedirect(contextPath + "/login");
            return false;          // STOP: don't let the request reach the controller
        }

        // Rule 2: admin pages are for ADMINs only
        if (path.startsWith("/admin") && !"ADMIN".equals(user.getRole())) {
            response.sendRedirect(contextPath + "/user/dashboard");
            return false;
        }

        return true;               // all good: let the request through
    }
}