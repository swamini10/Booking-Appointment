package Booking.Appointment.Service;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import Booking.Appointment.model.User;
import Booking.Appointment.repository.UserRepository;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User registerUser(String username, String password, String email, User.Role role) {
        logger.info("Attempting to register user: {}", username);
        if (userRepository.findByUsername(username).isPresent() || userRepository.findByEmail(email).isPresent()) {
            logger.warn("User registration failed: user already exists - {}", username);
            throw new RuntimeException("User already exists");
        }
        User user = new User(username, passwordEncoder.encode(password), email, role);
        User savedUser = userRepository.save(user);
        logger.info("User registered successfully: {}", username);
        return savedUser;
    }

    public Optional<User> findByUsername(String username) {
        logger.debug("Finding user by username: {}", username);
        return userRepository.findByUsername(username);
    }

    public boolean authenticate(String username, String password) {
        logger.info("Authenticating user: {}", username);
        Optional<User> user = findByUsername(username);
        boolean result = user.isPresent() && passwordEncoder.matches(password, user.get().getPassword());
        if (result) {
            logger.info("Authentication successful for: {}", username);
        } else {
            logger.warn("Authentication failed for: {}", username);
        }
        return result;
    }

    public void approveUser(Long userId) {
        logger.info("Approving user with ID: {}", userId);
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            user.get().setIsApproved(true);
            userRepository.save(user.get());
            logger.info("User approved: {}", userId);
        } else {
            logger.warn("User not found for approval: {}", userId);
        }
    }
}