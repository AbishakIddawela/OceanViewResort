-- ============================================================
-- Ocean View Resort – Database Schema
-- System: Distributed Online Room Reservation System
-- Author: Ocean View Resort Development Team
-- Version: 1.0.0
-- Date: 2026-03-02
-- ============================================================
-- Run this script in MySQL Workbench or via CLI:
--   mysql -u root -p < ocean_view_resort.sql
-- ============================================================

-- Create and select database
CREATE DATABASE IF NOT EXISTS ocean_view_resort
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE ocean_view_resort;

-- ============================================================
-- TABLE: users
-- Purpose: Stores system user accounts (staff/admin)
-- Used by: UserDAOImpl, LoginServlet, UserService
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id            INT          AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,         -- SHA-256 hashed
    role          ENUM('ADMIN','STAFF')          NOT NULL DEFAULT 'STAFF',
    full_name     VARCHAR(100) NOT NULL,
    created_at    TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    is_active     BOOLEAN      DEFAULT TRUE,
    INDEX idx_username (username)
) ENGINE=InnoDB;

-- ============================================================
-- TABLE: rooms
-- Purpose: Stores room types and their nightly rates
-- Used by: RoomDAOImpl, BillingService (Strategy pattern)
-- ============================================================
CREATE TABLE IF NOT EXISTS rooms (
    id              INT         AUTO_INCREMENT PRIMARY KEY,
    room_type       VARCHAR(50) NOT NULL UNIQUE,
    rate_per_night  DECIMAL(10,2) NOT NULL,
    description     TEXT,
    max_occupancy   INT         DEFAULT 2,
    is_available    BOOLEAN     DEFAULT TRUE,
    INDEX idx_room_type (room_type)
) ENGINE=InnoDB;

-- ============================================================
-- TABLE: reservations
-- Purpose: Core reservation data — central business entity
-- Used by: ReservationDAOImpl, ReservationServiceImpl, Servlets
-- Collections: ArrayList<Reservation>, TreeMap<Integer, Reservation>
-- ============================================================
CREATE TABLE IF NOT EXISTS reservations (
    id                 INT          AUTO_INCREMENT PRIMARY KEY,
    reservation_number INT          NOT NULL UNIQUE,       -- Business key
    guest_name         VARCHAR(100) NOT NULL,
    address            VARCHAR(255) NOT NULL,
    contact_number     VARCHAR(20)  NOT NULL,
    room_type          VARCHAR(50)  NOT NULL,
    check_in_date      DATE         NOT NULL,
    check_out_date     DATE         NOT NULL,
    total_amount       DECIMAL(10,2) DEFAULT 0.00,
    status             ENUM('CONFIRMED','CANCELLED','CHECKED_IN','CHECKED_OUT')
                                    NOT NULL DEFAULT 'CONFIRMED',
    created_by         VARCHAR(50),
    created_at         TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (room_type) REFERENCES rooms(room_type)
        ON UPDATE CASCADE,
    INDEX idx_reservation_number (reservation_number),
    INDEX idx_guest_name (guest_name),
    INDEX idx_check_in (check_in_date),
    CONSTRAINT chk_dates CHECK (check_out_date > check_in_date)
) ENGINE=InnoDB;

-- ============================================================
-- SEED DATA: Default Users
-- Password: admin123 (SHA-256 hash)
-- ============================================================
INSERT INTO users (username, password_hash, role, full_name) VALUES
('admin',    SHA2('admin123', 256), 'ADMIN', 'System Administrator'),
('staff001', SHA2('staff123', 256), 'STAFF', 'Priya Perera'),
('staff002', SHA2('staff456', 256), 'STAFF', 'Kamal Silva')
ON DUPLICATE KEY UPDATE username = username;

-- ============================================================
-- SEED DATA: Room Types with Rates (matches Strategy pattern)
-- ============================================================
INSERT INTO rooms (room_type, rate_per_night, description, max_occupancy) VALUES
('Standard', 10000.00, 'Comfortable standard room with garden view, air conditioning, and essential amenities.', 2),
('Deluxe',   15000.00, 'Premium deluxe room with partial ocean view, minibar, and enhanced amenities.', 2),
('Suite',    25000.00, 'Luxury suite with direct ocean view, private balcony, jacuzzi, and butler service.', 4)
ON DUPLICATE KEY UPDATE rate_per_night = VALUES(rate_per_night);

-- ============================================================
-- SEED DATA: Sample Reservations for Testing
-- ============================================================
INSERT INTO reservations (reservation_number, guest_name, address, contact_number,
                          room_type, check_in_date, check_out_date, total_amount, status, created_by)
VALUES
(1001, 'John Fernando',  '12, Galle Road, Colombo',    '0771234567', 'Standard', '2026-03-10', '2026-03-13', 30000.00, 'CONFIRMED', 'admin'),
(1002, 'Aisha Perera',   '45, Kandy Road, Matale',     '0762345678', 'Deluxe',   '2026-03-15', '2026-03-18', 45000.00, 'CONFIRMED', 'admin'),
(1003, 'Michael De Silva','8, Temple Street, Galle',   '0753456789', 'Suite',    '2026-03-20', '2026-03-25', 125000.00,'CONFIRMED', 'admin')
ON DUPLICATE KEY UPDATE guest_name = guest_name;

-- ============================================================
-- VERIFICATION QUERIES (optional, for testing setup)
-- ============================================================
-- SELECT * FROM users;
-- SELECT * FROM rooms;
-- SELECT * FROM reservations;
-- SELECT COUNT(*) AS total_reservations FROM reservations;

SELECT 'Ocean View Resort database setup complete!' AS Status;
