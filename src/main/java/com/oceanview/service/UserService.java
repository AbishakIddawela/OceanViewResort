package com.oceanview.service;

import com.oceanview.model.User;
import java.util.Optional;

/**
 * UserService – Business Layer Interface for authentication.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public interface UserService {

    /**
     * Authenticates a user by username and plain-text password.
     * The service layer performs SHA-256 hashing before calling DAO.
     *
     * @param username plain-text username
     * @param password plain-text password (will be hashed internally)
     * @return Optional<User> – present if authenticated
     */
    Optional<User> authenticate(String username, String password);
}
