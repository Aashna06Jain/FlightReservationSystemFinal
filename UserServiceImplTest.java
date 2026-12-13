package com.flight.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.flight.dao.UserDao;
import com.flight.form.LoginForm;
import com.flight.form.SignupForm;
import com.flight.model.User;
import com.flight.service.implementation.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserDao userDao;                 // FAKE storekeeper (no real database)

    @InjectMocks
    private UserServiceImpl userService;     // REAL brain, with the fake storekeeper plugged in

    // ---------- SIGN UP ----------

    @Test
    void register_withNewEmail_savesUserAndReturnsTrue() {
        SignupForm form = new SignupForm();
        form.setEmail("new@gmail.com");
        form.setPassword("secret123");
        form.setRole("USER");

        // Pretend: nobody has this email yet
        when(userDao.findByEmail("new@gmail.com")).thenReturn(null);

        boolean result = userService.register(form);

        assertTrue(result);                          // registration worked
        verify(userDao).save(any(User.class));       // and save() was really called
    }

    @Test
    void register_withExistingEmail_returnsFalseAndDoesNotSave() {
        SignupForm form = new SignupForm();
        form.setEmail("taken@gmail.com");
        form.setPassword("secret123");
        form.setRole("USER");

        // Pretend: this email already exists
        when(userDao.findByEmail("taken@gmail.com")).thenReturn(new User());

        boolean result = userService.register(form);

        assertFalse(result);                         // refused
        verify(userDao, never()).save(any(User.class));   // save() was NEVER called
    }

    @Test
    void register_cleansEmail_spacesAndCapitalLetters() {
        SignupForm form = new SignupForm();
        form.setEmail("  New@Gmail.COM ");
        form.setPassword("secret123");
        form.setRole("USER");

        // The service should look for the CLEANED email
        when(userDao.findByEmail("new@gmail.com")).thenReturn(null);

        assertTrue(userService.register(form));
    }

    // ---------- LOGIN ----------

    @Test
    void login_withCorrectDetails_returnsUser() {
        User saved = new User();
        saved.setEmail("ash@gmail.com");
        saved.setPassword("secret123");
        saved.setRole("USER");
        when(userDao.findByEmail("ash@gmail.com")).thenReturn(saved);

        LoginForm form = new LoginForm();
        form.setEmail("ash@gmail.com");
        form.setPassword("secret123");

        User result = userService.login(form);

        assertEquals("ash@gmail.com", result.getEmail());
    }

    @Test
    void login_withWrongPassword_returnsNull() {
        User saved = new User();
        saved.setEmail("ash@gmail.com");
        saved.setPassword("secret123");
        when(userDao.findByEmail("ash@gmail.com")).thenReturn(saved);

        LoginForm form = new LoginForm();
        form.setEmail("ash@gmail.com");
        form.setPassword("WRONG");

        assertNull(userService.login(form));
    }

    @Test
    void login_withUnknownEmail_returnsNull() {
        when(userDao.findByEmail("nobody@gmail.com")).thenReturn(null);

        LoginForm form = new LoginForm();
        form.setEmail("nobody@gmail.com");
        form.setPassword("anything");

        assertNull(userService.login(form));
    }
}