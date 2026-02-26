package com.oceanview.service.impl;

import com.oceanview.dao.UserDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.User;
import com.oceanview.service.UserService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * UserServiceImpl – Business Layer for user authentication.
 *
 * SECURITY: Plain-text password is SHA-256 hashed in this service layer
 * BEFORE being sent to the DAO/database. Passwords never travel as plaintext
 * beyond this method.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class UserServiceImpl implements UserService {

    private static final Logger logger = Logger.getLogger(UserServiceImpl.class.getName());
    private final UserDAO userDAO;

    public UserServiceImpl() {
        this.userDAO = DAOFactory.getUserDAO(); // Factory pattern usage
    }

    @Override
    public Optional<User> authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
            return Optional.empty();
        }

        String passwordHash = sha256(password);
        return userDAO.authenticate(username.trim(), passwordHash);
    }

    /**
     * Computes SHA-256 hash of a plain-text string.
     * Used for secure password comparison without storing plain text.
     *
     * @param input the plain-text password
     * @return hexadecimal SHA-256 hash string
     */
    public static String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1)
                    hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            logger.log(Level.SEVERE, "SHA-256 algorithm not available.", e);
            throw new RuntimeException("Security configuration error.", e);
        }
    }
}
