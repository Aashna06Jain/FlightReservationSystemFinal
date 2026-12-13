package com.flight.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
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

import com.flight.form.SignupForm;
import com.flight.service.UserService;

@ExtendWith(MockitoExtension.class)
class SignupControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private SignupController signupController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setPrefix("/WEB-INF/views/");
        viewResolver.setSuffix(".jsp");

        mockMvc = MockMvcBuilders.standaloneSetup(signupController)
                .setViewResolvers(viewResolver)
                .build();
    }

    @Test
    void showSignupPage_returnsSignupViewWithEmptyForm() throws Exception {
        mockMvc.perform(get("/signup"))
               .andExpect(status().isOk())
               .andExpect(view().name("signup"))
               .andExpect(model().attributeExists("signupForm"));
    }

    @Test
    void signup_withEmptyFields_showsErrorsOnAllThree() throws Exception {
        mockMvc.perform(post("/signup")
                    .param("email", "")
                    .param("password", "")
                    .param("role", ""))
               .andExpect(view().name("signup"))
               .andExpect(model().attributeHasFieldErrors("signupForm", "email", "password", "role"));
    }

    @Test
    void signup_withBadEmailAndShortPassword_showsErrors() throws Exception {
        mockMvc.perform(post("/signup")
                    .param("email", "abc")
                    .param("password", "123")
                    .param("role", "USER"))
               .andExpect(view().name("signup"))
               .andExpect(model().attributeHasFieldErrors("signupForm", "email", "password"));
    }

    @Test
    void signup_withValidDetails_redirectsToLoginWithSuccessMessage() throws Exception {
        when(userService.register(any(SignupForm.class))).thenReturn(true);

        mockMvc.perform(post("/signup")
                    .param("email", "new@gmail.com")
                    .param("password", "secret123")
                    .param("role", "USER"))
               .andExpect(status().is3xxRedirection())
               .andExpect(redirectedUrl("/login"))
               .andExpect(flash().attributeExists("successMessage"));
    }

    @Test
    void signup_withExistingEmail_showsDuplicateError() throws Exception {
        when(userService.register(any(SignupForm.class))).thenReturn(false);

        mockMvc.perform(post("/signup")
                    .param("email", "taken@gmail.com")
                    .param("password", "secret123")
                    .param("role", "USER"))
               .andExpect(view().name("signup"))
               .andExpect(model().attributeHasFieldErrorCode("signupForm", "email", "duplicate"));
    }
}