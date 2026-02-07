package Booking.Appointment.service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import Booking.Appointment.Service.UserService;
import Booking.Appointment.model.User;
import Booking.Appointment.repository.UserRepository;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private BCryptPasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        passwordEncoder = new BCryptPasswordEncoder();
    }

    @Test
    void testRegisterUser_Success() {
        User user = new User("testuser", "password", "test@example.com", User.Role.student);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.registerUser("testuser", "password", "test@example.com", User.Role.student);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegisterUser_UserExists() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(new User()));

        Exception exception = assertThrows(RuntimeException.class, () -> {
            userService.registerUser("testuser", "password", "test@example.com", User.Role.student);
        });

        assertEquals("User already exists", exception.getMessage());
    }

    @Test
    void testAuthenticate_Success() {
        User user = new User("testuser", passwordEncoder.encode("password"), "test@example.com", User.Role.student);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        boolean result = userService.authenticate("testuser", "password");

        assertTrue(result);
    }

    @Test
    void testAuthenticate_Failure() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());

        boolean result = userService.authenticate("testuser", "password");

        assertFalse(result);
    }
}