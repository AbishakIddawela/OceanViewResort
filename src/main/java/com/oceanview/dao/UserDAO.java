package com.oceanview.dao;

import com.oceanview.model.User;
import java.util.Optional;

/**
 * UserDAO – Data Access Object Interface for user authentication.
 *
 * ARCHITECTURE: Data Access Layer
 * SOLID: Interface Segregation – only user-related DB operations.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public interface UserDAO {

    /**
     * Retrieves a user by username for authentication.
     * @param username the login username
     * @return Optional<User> – present if found, empty otherwise
     */
    Optional<User> findByUsername(String username);

    /**
     * Saves a new user record (admin only operation).
     * @param user User object with hashed password
     * @return true if saved successfully
     */
    boolean save(User user);

    /**
     * Validates username + hashed password combination.
     * @param username the username
     * @param passwordHash the SHA-256 hash of the entered password
     * @return Optional<User> if credentials are valid
     */
    Optional<User> authenticate(String username, String passwordHash);
}
