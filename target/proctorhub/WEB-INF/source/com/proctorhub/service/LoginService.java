package com.proctorhub.service;
import com.proctorhub.dao.UserRepository;
import com.proctorhub.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

/**
 * Service for authenticating users via email and password
 */
@Dependent
public class LoginService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginService.class);

    private final UserRepository userRepository;
    private final PasswordService passwordService;

    /**
     * @param userRepository repository for user persistence operations
     * @param passwordService service for password hashing and comparison
     */
    @Inject
    public LoginService(UserRepository userRepository, PasswordService passwordService){
        this.userRepository = userRepository;
        this.passwordService = passwordService;
    }

    /**
     * Authenticates a user by email and password.
     *
     * @param email the user's email address
     * @param enteredPassword the plaintext password the user entered at login
     * @return the authenticated {@link User}
     * @throws IllegalArgumentException if email/passsword are not correct or if account unverified
     */
    public User authenticateUser(String email, String enteredPassword) {
        User user = userRepository.findByEmail(email);

        if ((user == null) || (!passwordService.matches(enteredPassword, user.getPasswordHash()))){
            LOGGER.warn("Login attempt with email: {} that does not exist in system or passwords that do not match", email);
            throw new IllegalArgumentException("An incorrect email or password was entered");
        }
        if (!user.isVerified()) {
            LOGGER.warn("Attempted login with an account that is not verified");
            throw new IllegalArgumentException("Account is not verified.\nPlease verify account by email.");
        }

        LOGGER.info("Login successful for instId={} email={}", user.getInstId(), user.getEmail());
        return user;
    }
}
