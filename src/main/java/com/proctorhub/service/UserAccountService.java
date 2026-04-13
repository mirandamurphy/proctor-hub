package com.proctorhub.service;

import com.proctorhub.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

/**
 * Facade service coordinating user account operations including
 * registration, verification, and login.
 */
@Dependent
public class UserAccountService {

    private final RegistrationValidator registrationValidator;
    private final RegistrationService registrationService;
    private final AccountVerificationService accountVerificationService;
    private final LoginService loginService;
    private final EmailService emailService;
    private final PasswordService passwordService;

    private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountService.class);

    /**
     * @param registrationValidator     validates registration input
     * @param registrationService       handles user registration persistence
     * @param accountVerificationService handles account verification
     * @param loginService              handles user authentication
     * @param emailService              handles email sending
     * @param passwordService           handles password hashing
     */
    @Inject
    public UserAccountService(RegistrationValidator registrationValidator, RegistrationService registrationService, AccountVerificationService accountVerificationService, LoginService loginService, EmailService emailService, PasswordService passwordService) {
        this.registrationValidator = registrationValidator;
        this.registrationService = registrationService;
        this.accountVerificationService = accountVerificationService;
        this.loginService = loginService;
        this.emailService = emailService;
        this.passwordService = passwordService;
    }

    /**
     * Validates, registers a new user, and sends a verification email.
     *
     * @param email           the user's email
     * @param password        the plaintext password
     * @param confirmPassword the confirmation password
     * @param instId          the institution ID
     * @param firstName       the user's first name
     * @param lastName        the user's last name
     * @return the verification email token
     * @throws IllegalArgumentException if validation fails or user creation fails
     */
    public String registerUser(String email, String password, String confirmPassword, String instId, String firstName, String lastName){
        registrationValidator.validateRegistration(instId, email, firstName, lastName, password, confirmPassword);
        String passwordHash =  passwordService.hashPassword(password);
        if(registrationService.registerUser(email, passwordHash, instId, firstName, lastName)) {
            return emailService.sendVerificationEmail(email);
        }
        LOGGER.error("New user was not created because createNewUser() in UserDao returned false for instId: {} email: {}", instId, email);
        throw new IllegalArgumentException("Failed to create new user");
    }

    /**
     * Resends the verification email to the given address.
     *
     * @param email the user's email
     * @return the verification email token
     */
    public String resendVerificationEmail(String email){
        return emailService.sendVerificationEmail(email);
    }

    /**
     * Verifies a user's account using the provided token.
     *
     * @param instId       the user's institution ID
     * @param enteredToken the token entered by the user
     * @param token        the expected verification token
     * @throws IllegalArgumentException if the token is invalid
     */
    public void verifyAccount(String instId, String enteredToken, String token){
        accountVerificationService.markAccountVerified(instId, enteredToken, token);
    }

    /**
     * Authenticates a user by email and password.
     *
     * @param email    the user's email
     * @param password the plaintext password
     * @return the authenticated {@link User}
     * @throws IllegalArgumentException if credentials are invalid or account is unverified
     */
    public User login(String email, String password){
        return loginService.authenticateUser(email, password);
    }


}
