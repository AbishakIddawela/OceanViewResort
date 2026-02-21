package com.oceanview.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DBConnectionPool – Singleton Pattern for Database Connectivity.
 *
 * <p>
 * Design Pattern: Creational → Singleton (double-checked locking, thread-safe).
 * </p>
 * <p>
 * SOLID: Single Responsibility – manages only JDBC connection lifecycle.
 * </p>
 * <p>
 * Justification: Prevents multiple instances, centralises configuration, avoids
 * resource leaks from uncontrolled Connection creation across servlets.
 * </p>
 *
 * @author Ocean View Resort Dev Team
 * @version 1.0.0
 */
public class DBConnectionPool {

    private static volatile DBConnectionPool instance;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/ocean_view_resort?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    private static final Logger logger = Logger.getLogger(DBConnectionPool.class.getName());

    private DBConnectionPool() {
        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found.", e);
        }
    }

    /**
     * Returns the single Singleton instance (thread-safe double-checked locking).
     */
    public static DBConnectionPool getInstance() {
        if (instance == null) {
            synchronized (DBConnectionPool.class) {
                if (instance == null) {
                    instance = new DBConnectionPool();
                }
            }
        }
        return instance;
    }

    /**
     * Opens a fresh JDBC Connection. Callers must close it (use
     * try-with-resources).
     * 
     * @return live {@link Connection}
     * @throws SQLException on connection failure
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /** Safely closes a Connection, suppressing exceptions. */
    public void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                logger.log(Level.WARNING, "Failed to close connection.", e);
            }
        }
    }
}
