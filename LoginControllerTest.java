package com.flight.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.flight.form.LoginForm;
import com.flight.model.User;
import com.flight.service.UserService;

@ExtendWith(MockitoExtension.class)
class LoginControllerTest {

    @Mock
    private UserService userService;             // FAKE brain

    @InjectMocks
    private LoginController loginController;     // REAL waiter

    private MockMvc mockMvc;                     // pretend browser

    @BeforeEach
    void setUp() {
        // Same "plate finder" as in dispatcher-servlet.xml
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setPrefix("/WEB-INF/views/");
        viewResolver.setSuffix(".jsp");

        mockMvc = MockMvcBuilders.standaloneSetup(loginController)
                .setViewResolvers(viewResolver)
                .build();
    }

    @Test
    void showLoginPage_returnsLoginViewWithEmptyForm() throws Exception {
        mockMvc.perform(get("/login"))
               .andExpect(status().isOk())
               .andExpect(view().name("login"))
               .andExpect(model().attributeExists("loginForm"));
    }

    @Test
    void login_withEmptyFields_showsValidationErrors() throws Exception {
        mockMvc.perform(post("/login")
                    .param("email", "")
                    .param("password", ""))
               .andExpect(view().name("login"))
               .andExpect(model().attributeHasFieldErrors("loginForm", "email", "password"));
    }

    @Test
    void login_withInvalidEmailFormat_showsEmailError() throws Exception {
        mockMvc.perform(post("/login")
                    .param("email", "abc")
                    .param("password", "secret123"))
               .andExpect(view().name("login"))
               .andExpect(model().attributeHasFieldErrors("loginForm", "email"));
    }

    @Test
    void login_withWrongDetails_showsErrorMessage() throws Exception {
        when(userService.login(any(LoginForm.class))).thenReturn(null);

        mockMvc.perform(post("/login")
                    .param("email", "ash@gmail.com")
                    .param("password", "wrong123"))
               .andExpect(view().name("login"))
               .andExpect(model().attribute("errorMessage", "Invalid email or password"));
    }

    @Test
    void login_asUser_redirectsToUserDashboard() throws Exception {
        User user = new User();
        user.setUserId(1L);
        user.setEmail("ash@gmail.com");
        user.setRole("USER");
        when(userService.login(any(LoginForm.class))).thenReturn(user);

        mockMvc.perform(post("/login")
                    .param("email", "ash@gmail.com")
                    .param("password", "secret123"))
               .andExpect(status().is3xxRedirection())
               .andExpect(redirectedUrl("/user/dashboard"));
    }

    @Test
    void login_asAdmin_redirectsToAdminDashboard() throws Exception {
        User admin = new User();
        admin.setUserId(2L);
        admin.setEmail("admin@gmail.com");
        admin.setRole("ADMIN");
        when(userService.login(any(LoginForm.class))).thenReturn(admin);

        mockMvc.perform(post("/login")
                    .param("email", "admin@gmail.com")
                    .param("password", "secret123"))
               .andExpect(redirectedUrl("/admin/dashboard"));
    }

    @Test
    void login_afterClickingBook_redirectsBackToBooking() throws Exception {
        User user = new User();
        user.setUserId(1L);
        user.setEmail("ash@gmail.com");
        user.setRole("USER");
        when(userService.login(any(LoginForm.class))).thenReturn(user);

        mockMvc.perform(post("/login")
                    .param("email", "ash@gmail.com")
                    .param("password", "secret123")
                    .sessionAttr("pendingFlightId", 5L))     // user clicked "Book" on flight 5
               .andExpect(redirectedUrl("/booking/5"));
    }

    @Test
    void logout_redirectsToHome() throws Exception {
        mockMvc.perform(get("/logout"))
               .andExpect(redirectedUrl("/home"));
    }
}