package com.oceanview.dao.impl;

import com.oceanview.dao.UserDAO;
import com.oceanview.model.User;
import com.oceanview.util.DBConnectionPool;

import java.sql.*;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * UserDAOImpl – JDBC Implementation of UserDAO
 *
 * SECURITY: All password comparisons use SHA-256 hashes via MySQL's SHA2()
 * function. Plain-text passwords are never stored or transmitted to SQL.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class UserDAOImpl implements UserDAO {

    private static final Logger logger = Logger.getLogger(UserDAOImpl.class.getName());
    private final DBConnectionPool dbPool;

    private static final String SQL_FIND_BY_USERNAME =
        "SELECT * FROM users WHERE username = ? AND is_active = TRUE";

    private static final String SQL_AUTHENTICATE =
        "SELECT * FROM users WHERE username = ? AND password_hash = ? AND is_active = TRUE";

    private static final String SQL_SAVE_USER =
        "INSERT INTO users (username, password_hash, role, full_name) VALUES (?, ?, ?, ?)";

    public UserDAOImpl() {
        this.dbPool = DBConnectionPool.getInstance();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_USERNAME)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSet(rs));
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error finding user by username.", e);
            throw new RuntimeException("Database error during user lookup.", e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<User> authenticate(String username, String passwordHash) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_AUTHENTICATE)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    logger.info("User authenticated: " + username);
                    return Optional.of(mapResultSet(rs));
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error authenticating user.", e);
            throw new RuntimeException("Database error during authentication.", e);
        }
        logger.warning("Authentication failed for: " + username);
        return Optional.empty();
    }

    @Override
    public boolean save(User user) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SAVE_USER)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getFullName());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saving user.", e);
            throw new RuntimeException("Database error while saving user.", e);
        }
    }

    private User mapResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId          (rs.getInt    ("id"));
        user.setUsername    (rs.getString ("username"));
        user.setPasswordHash(rs.getString ("password_hash"));
        user.setRole        (rs.getString ("role"));
        user.setFullName    (rs.getString ("full_name"));
        user.setActive      (rs.getBoolean("is_active"));
        return user;
    }
}
