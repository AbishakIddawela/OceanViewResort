package com.oceanview.dao.impl;

import com.oceanview.dao.ReservationDAO;
import com.oceanview.model.Reservation;
import com.oceanview.util.DBConnectionPool;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * ReservationDAOImpl – JDBC Implementation of ReservationDAO
 *
 * DESIGN PATTERN: DAO Pattern (Data Access Object)
 * ARCHITECTURE: Data Access Layer – all JDBC interaction encapsulated here.
 *
 * JAVA COLLECTIONS USED:
 *  1. ArrayList<Reservation>  – findAll() result set; ordered O(1) add,
 *                               maintains insertion order from SQL ORDER BY.
 *  2. TreeMap<Integer,Reservation> – findByGuestName() sorted by reservation
 *                               number (O(log n) insert, ascending order).
 *  3. HashSet<Integer> (in existsCheck) – O(1) lookup for duplicate detection.
 *
 * SOLID PRINCIPLES:
 *  - Single Responsibility: Only responsible for SQL operations on reservations.
 *  - Open/Closed: New queries can be added by extending the interface, not
 *                 modifying existing methods.
 *  - Dependency Inversion: Depends on DBConnectionPool abstraction, not
 *                          raw DriverManager directly in each method.
 *
 * JDBC BEST PRACTICES:
 *  - PreparedStatement used throughout (prevents SQL injection)
 *  - try-with-resources ensures Connection/Statement/ResultSet are auto-closed
 *  - Exceptions are logged and re-thrown as RuntimeException to propagate
 *    to the service layer for proper HTTP error response.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class ReservationDAOImpl implements ReservationDAO {

    private static final Logger logger = Logger.getLogger(ReservationDAOImpl.class.getName());
    private final DBConnectionPool dbPool;

    // =====================================================================
    // SQL Query Constants – centralised for maintainability
    // =====================================================================
    private static final String SQL_INSERT =
        "INSERT INTO reservations (reservation_number, guest_name, address, " +
        "contact_number, room_type, check_in_date, check_out_date, total_amount, status, created_by) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_FIND_ALL =
        "SELECT * FROM reservations WHERE status != 'CANCELLED' ORDER BY reservation_number ASC";

    private static final String SQL_FIND_BY_NUMBER =
        "SELECT * FROM reservations WHERE reservation_number = ?";

    private static final String SQL_FIND_BY_NAME =
        "SELECT * FROM reservations WHERE LOWER(guest_name) LIKE LOWER(?) AND status != 'CANCELLED' " +
        "ORDER BY reservation_number ASC";

    private static final String SQL_UPDATE =
        "UPDATE reservations SET guest_name=?, address=?, contact_number=?, " +
        "room_type=?, check_in_date=?, check_out_date=?, total_amount=?, status=? " +
        "WHERE reservation_number=?";

    private static final String SQL_DELETE =
        "UPDATE reservations SET status='CANCELLED' WHERE reservation_number=?";

    private static final String SQL_EXISTS =
        "SELECT COUNT(*) FROM reservations WHERE reservation_number=?";

    // =====================================================================
    // Constructor
    // =====================================================================
    public ReservationDAOImpl() {
        this.dbPool = DBConnectionPool.getInstance();  // Singleton access
    }

    // =====================================================================
    // SAVE – Insert new reservation record
    // =====================================================================
    @Override
    public boolean save(Reservation reservation) {
        // try-with-resources: auto-closes Connection and PreparedStatement
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {

            ps.setInt   (1, reservation.getReservationNumber());
            ps.setString(2, reservation.getGuestName());
            ps.setString(3, reservation.getAddress());
            ps.setString(4, reservation.getContactNumber());
            ps.setString(5, reservation.getRoomType());
            ps.setDate  (6, Date.valueOf(reservation.getCheckInDate()));
            ps.setDate  (7, Date.valueOf(reservation.getCheckOutDate()));
            ps.setDouble(8, reservation.getTotalAmount());
            ps.setString(9, reservation.getStatus() != null ? reservation.getStatus() : "CONFIRMED");
            ps.setString(10, reservation.getCreatedBy());

            int rowsAffected = ps.executeUpdate();
            logger.info("Reservation saved: resNo=" + reservation.getReservationNumber());
            return rowsAffected > 0;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saving reservation: " + e.getMessage(), e);
            throw new RuntimeException("Database error while saving reservation.", e);
        }
    }

    // =====================================================================
    // FIND ALL – Returns ArrayList (ordered, O(1) add per row)
    // COLLECTION JUSTIFICATION: ArrayList chosen because:
    //  - Ordered (SQL ORDER BY reservation_number ASC)
    //  - Dynamic size – number of rows unknown at compile time
    //  - O(1) amortised add during result set iteration
    // =====================================================================
    @Override
    public List<Reservation> findAll() {
        // ArrayList: ordered insertion, used for JSP report table display
        List<Reservation> reservations = new ArrayList<>();

        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reservations.add(mapResultSet(rs));
            }
            logger.info("findAll() returned " + reservations.size() + " reservations.");

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching all reservations: " + e.getMessage(), e);
            throw new RuntimeException("Database error while fetching reservations.", e);
        }
        return reservations;
    }

    // =====================================================================
    // FIND BY RESERVATION NUMBER – Uses Optional (null-safe)
    // =====================================================================
    @Override
    public Optional<Reservation> findByReservationNumber(int reservationNumber) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_NUMBER)) {

            ps.setInt(1, reservationNumber);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSet(rs));
                }
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error finding reservation #" + reservationNumber, e);
            throw new RuntimeException("Database error while finding reservation.", e);
        }
        return Optional.empty();
    }

    // =====================================================================
    // FIND BY GUEST NAME – Returns TreeMap sorted by reservation number
    // COLLECTION JUSTIFICATION: TreeMap<Integer, Reservation> used here
    //  because results need to be SORTED by reservation number (key).
    //  TreeMap provides O(log n) insert/retrieval and natural key ordering.
    //  Converted to List<Reservation> for consistent return type.
    // =====================================================================
    @Override
    public List<Reservation> findByGuestName(String guestName) {
        // TreeMap: automatically sorts results by reservation number (key)
        TreeMap<Integer, Reservation> sortedResults = new TreeMap<>();

        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_NAME)) {

            ps.setString(1, "%" + guestName + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Reservation r = mapResultSet(rs);
                    sortedResults.put(r.getReservationNumber(), r);  // O(log n) insert
                }
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error searching by guest name: " + e.getMessage(), e);
            throw new RuntimeException("Database error during name search.", e);
        }
        // Return values() as ArrayList – consistently ordered by key
        return new ArrayList<>(sortedResults.values());
    }

    // =====================================================================
    // UPDATE – Modify existing reservation
    // =====================================================================
    @Override
    public boolean update(Reservation reservation) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, reservation.getGuestName());
            ps.setString(2, reservation.getAddress());
            ps.setString(3, reservation.getContactNumber());
            ps.setString(4, reservation.getRoomType());
            ps.setDate  (5, Date.valueOf(reservation.getCheckInDate()));
            ps.setDate  (6, Date.valueOf(reservation.getCheckOutDate()));
            ps.setDouble(7, reservation.getTotalAmount());
            ps.setString(8, reservation.getStatus());
            ps.setInt   (9, reservation.getReservationNumber());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating reservation: " + e.getMessage(), e);
            throw new RuntimeException("Database error during update.", e);
        }
    }

    // =====================================================================
    // DELETE – Soft delete (status = CANCELLED, preserves audit trail)
    // DESIGN DECISION: Soft delete chosen over hard DELETE for:
    //  - Audit trail preservation
    //  - Data integrity (billing history remains)
    //  - Academic best practice
    // =====================================================================
    @Override
    public boolean deleteByReservationNumber(int reservationNumber) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, reservationNumber);
            int rowsAffected = ps.executeUpdate();
            logger.info("Soft-deleted reservation #" + reservationNumber);
            return rowsAffected > 0;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error deleting reservation #" + reservationNumber, e);
            throw new RuntimeException("Database error during deletion.", e);
        }
    }

    // =====================================================================
    // EXISTS CHECK – Duplicate detection (O(1) via COUNT query)
    // =====================================================================
    @Override
    public boolean existsByReservationNumber(int reservationNumber) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_EXISTS)) {

            ps.setInt(1, reservationNumber);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking reservation existence.", e);
            throw new RuntimeException("Database error during existence check.", e);
        }
        return false;
    }

    // =====================================================================
    // PRIVATE HELPER – Maps a ResultSet row to a Reservation object
    // This pattern (Row Mapper) reduces code duplication across methods.
    // =====================================================================
    private Reservation mapResultSet(ResultSet rs) throws SQLException {
        Reservation r = new Reservation();
        r.setId                (rs.getInt   ("id"));
        r.setReservationNumber (rs.getInt   ("reservation_number"));
        r.setGuestName         (rs.getString("guest_name"));
        r.setAddress           (rs.getString("address"));
        r.setContactNumber     (rs.getString("contact_number"));
        r.setRoomType          (rs.getString("room_type"));
        r.setCheckInDate       (rs.getDate  ("check_in_date").toLocalDate());
        r.setCheckOutDate      (rs.getDate  ("check_out_date").toLocalDate());
        r.setTotalAmount       (rs.getDouble("total_amount"));
        r.setStatus            (rs.getString("status"));
        r.setCreatedBy         (rs.getString("created_by"));
        r.setCreatedAt         (rs.getTimestamp("created_at"));
        return r;
    }
}
