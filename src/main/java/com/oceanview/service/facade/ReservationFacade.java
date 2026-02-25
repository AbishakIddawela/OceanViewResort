package com.oceanview.service.facade;

import com.oceanview.model.Bill;
import com.oceanview.model.Reservation;
import com.oceanview.model.User;
import com.oceanview.service.BillingService;
import com.oceanview.service.ReservationService;
import com.oceanview.service.UserService;
import com.oceanview.service.impl.BillingServiceImpl;
import com.oceanview.service.impl.ReservationServiceImpl;
import com.oceanview.service.impl.UserServiceImpl;

import java.util.List;
import java.util.Optional;

/**
 * ReservationFacade – Facade Pattern Implementation
 *
 * DESIGN PATTERN: Structural → Facade Pattern
 *
 * RATIONALE:
 * The Facade pattern provides a simplified, unified interface to the complex
 * business layer. Without it, every Servlet would need to instantiate and
 * coordinate multiple service objects (ReservationService, BillingService,
 * UserService) — creating tight coupling and violating the Law of Demeter.
 *
 * With the Facade:
 * - Servlets interact with ONE class only
 * - The internal decomposition of services is hidden from the presentation
 * layer
 * - Adding new services (e.g., NotificationService) requires only extending
 * this Facade, not modifying every servlet
 *
 * IMPACT ON MAINTAINABILITY:
 * Changes to the service layer structure are absorbed by the Facade.
 * Servlets remain unchanged when business logic is reorganised.
 *
 * IMPACT ON COUPLING:
 * Loose coupling between Presentation (Servlets) and Business (Services).
 * Presentation layer only depends on this single Facade class.
 *
 * IMPACT ON SCALABILITY:
 * New business features can be exposed through the Facade without ripple
 * effects to the Servlet layer.
 *
 * CRITICAL EVALUATION:
 * ADVANTAGE: Significantly simplifies servlet code, enforces layer separation.
 * LIMITATION: The Facade can grow large if too many operations are added.
 * In such cases, sub-facades may be introduced (Façade decomposition).
 *
 * UML Relationship (Structural):
 * LoginServlet → ReservationFacade → UserService
 * ReservationServlet → ReservationFacade → ReservationService
 * BillingServlet → ReservationFacade → BillingService
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class ReservationFacade {

    // =====================================================================
    // Internal service dependencies – hidden from the Servlet layer
    // =====================================================================
    private final ReservationService reservationService;
    private final BillingService billingService;
    private final UserService userService;

    // =====================================================================
    // Singleton-like static instance for application-wide use
    // =====================================================================
    private static ReservationFacade instance;

    private ReservationFacade() {
        this.reservationService = new ReservationServiceImpl();
        this.billingService = new BillingServiceImpl();
        this.userService = new UserServiceImpl();
    }

    /** Returns the shared Facade instance (lazy initialisation). */
    public static synchronized ReservationFacade getInstance() {
        if (instance == null) {
            instance = new ReservationFacade();
        }
        return instance;
    }

    // =====================================================================
    // AUTHENTICATION – Delegates to UserService
    // =====================================================================
    /**
     * Authenticates a system user by username and plain-text password.
     * 
     * @return Optional<User> if credentials are valid
     */
    public Optional<User> login(String username, String password) {
        return userService.authenticate(username, password);
    }

    // =====================================================================
    // RESERVATION OPERATIONS – Delegates to ReservationService
    // =====================================================================
    /**
     * Creates a new reservation after full business validation.
     * 
     * @throws IllegalArgumentException if any business rule is violated
     */
    public boolean addReservation(Reservation reservation) {
        return reservationService.createReservation(reservation);
    }

    /** Returns all active reservations sorted by number (ArrayList from DAO). */
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    /** Finds a reservation by its unique business key. */
    public Optional<Reservation> getReservation(int reservationNumber) {
        return reservationService.getReservationByNumber(reservationNumber);
    }

    /** Searches reservations by guest name (partial, case-insensitive). */
    public List<Reservation> searchByGuest(String guestName) {
        return reservationService.searchByGuestName(guestName);
    }

    /** Soft-cancels a reservation by reservation number. */
    public boolean cancelReservation(int reservationNumber) {
        return reservationService.cancelReservation(reservationNumber);
    }

    // =====================================================================
    // BILLING OPERATION – Delegates to BillingService + Strategy Pattern
    // =====================================================================
    /**
     * Computes a complete Bill for a reservation.
     * Internally selects the correct BillingStrategy via HashMap.
     */
    public Bill computeBill(Reservation reservation) {
        return billingService.computeBill(reservation);
    }

    /**
     * Convenience method: finds reservation then computes its bill.
     * 
     * @param reservationNumber the reservation number to bill
     * @return Optional<Bill> – empty if reservation not found
     */
    public Optional<Bill> computeBillByNumber(int reservationNumber) {
        return getReservation(reservationNumber)
                .map(this::computeBill);
    }
}
