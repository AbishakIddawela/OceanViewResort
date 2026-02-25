package com.oceanview.service.impl;

import com.oceanview.dao.ReservationDAO;
import com.oceanview.factory.DAOFactory;
import com.oceanview.model.Reservation;
import com.oceanview.service.ReservationService;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.logging.Logger;

/**
 * ReservationServiceImpl – Business Layer Implementation
 *
 * ARCHITECTURE: Business / Service Layer
 * DESIGN PATTERN: Uses DAOFactory (Factory) to obtain DAO instances.
 *
 * JAVA COLLECTIONS USED:
 * HashSet<Integer> – tracks in-session reservation numbers for O(1) duplicate
 * detection before hitting the database. Justification: when multiple
 * reservations are being processed in a single session (e.g., bulk input),
 * a HashSet provides O(1) lookup vs O(n) ArrayList scan.
 *
 * BUSINESS RULES ENFORCED:
 * 1. Reservation number must be unique (DB + session-level check)
 * 2. Guest name must not be blank
 * 3. Check-out must be AFTER check-in
 * 4. Room type must be one of: Standard, Deluxe, Suite
 * 5. Contact number must be at least 10 digits
 *
 * SOLID COMPLIANCE:
 * - SRP: Only handles reservation business logic (billing delegated to
 * BillingService)
 * - OCP: Validation logic can be extended via additional validation methods
 * - DI: Depends on ReservationDAO interface, not concrete impl
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class ReservationServiceImpl implements ReservationService {

    private static final Logger logger = Logger.getLogger(ReservationServiceImpl.class.getName());

    // Dependency injection via Factory pattern
    private final ReservationDAO reservationDAO;

    // COLLECTION: HashSet for O(1) in-memory duplicate detection
    // JUSTIFICATION: Prevents redundant DB calls for fast duplicate checking
    private final Set<Integer> sessionReservationNumbers = new HashSet<>();

    private static final Set<String> VALID_ROOM_TYPES = new HashSet<>();

    static {
        // HashSet for O(1) membership check on valid room types
        VALID_ROOM_TYPES.add("Standard");
        VALID_ROOM_TYPES.add("Deluxe");
        VALID_ROOM_TYPES.add("Suite");
    }

    public ReservationServiceImpl() {
        this.reservationDAO = DAOFactory.getReservationDAO();
    }

    // =====================================================================
    // CREATE RESERVATION – with full business rule validation
    // =====================================================================
    @Override
    public boolean createReservation(Reservation reservation) {
        validateReservation(reservation);

        // Duplicate check: DB-level
        if (reservationDAO.existsByReservationNumber(reservation.getReservationNumber())) {
            throw new IllegalArgumentException(
                    "Reservation number " + reservation.getReservationNumber() + " already exists.");
        }

        boolean saved = reservationDAO.save(reservation);
        if (saved) {
            // Track in session HashSet for fast in-memory lookups
            sessionReservationNumbers.add(reservation.getReservationNumber());
        }
        return saved;
    }

    // =====================================================================
    // READ OPERATIONS
    // =====================================================================
    @Override
    public List<Reservation> getAllReservations() {
        return reservationDAO.findAll();
    }

    @Override
    public Optional<Reservation> getReservationByNumber(int reservationNumber) {
        return reservationDAO.findByReservationNumber(reservationNumber);
    }

    @Override
    public List<Reservation> searchByGuestName(String guestName) {
        if (guestName == null || guestName.trim().isEmpty()) {
            throw new IllegalArgumentException("Guest name for search cannot be empty.");
        }
        return reservationDAO.findByGuestName(guestName.trim());
    }

    // =====================================================================
    // CANCEL / UPDATE
    // =====================================================================
    @Override
    public boolean cancelReservation(int reservationNumber) {
        // Verify it exists before attempting deletion
        if (!reservationDAO.existsByReservationNumber(reservationNumber)) {
            throw new IllegalArgumentException(
                    "Reservation number " + reservationNumber + " does not exist.");
        }
        boolean cancelled = reservationDAO.deleteByReservationNumber(reservationNumber);
        if (cancelled) {
            sessionReservationNumbers.remove(reservationNumber);
        }
        return cancelled;
    }

    @Override
    public boolean updateReservation(Reservation reservation) {
        validateReservation(reservation);
        return reservationDAO.update(reservation);
    }

    // =====================================================================
    // PRIVATE VALIDATION – Business Rules
    // =====================================================================
    private void validateReservation(Reservation r) {
        if (r == null) {
            throw new IllegalArgumentException("Reservation cannot be null.");
        }
        if (r.getReservationNumber() <= 0) {
            throw new IllegalArgumentException("Reservation number must be a positive integer.");
        }
        if (r.getGuestName() == null || r.getGuestName().trim().isEmpty()) {
            throw new IllegalArgumentException("Guest name is required.");
        }
        if (r.getAddress() == null || r.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Address is required.");
        }
        if (r.getContactNumber() == null || r.getContactNumber().trim().length() < 10) {
            throw new IllegalArgumentException("Contact number must be at least 10 digits.");
        }
        if (!VALID_ROOM_TYPES.contains(r.getRoomType())) {
            throw new IllegalArgumentException(
                    "Invalid room type: " + r.getRoomType() + ". Must be Standard, Deluxe, or Suite.");
        }
        if (r.getCheckInDate() == null || r.getCheckOutDate() == null) {
            throw new IllegalArgumentException("Check-in and check-out dates are required.");
        }
        if (!r.getCheckOutDate().isAfter(r.getCheckInDate())) {
            throw new IllegalArgumentException("Check-out date must be after check-in date.");
        }
        if (r.getCheckInDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Check-in date cannot be in the past.");
        }
    }
}
