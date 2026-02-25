package com.oceanview.service;

import com.oceanview.model.Reservation;
import java.util.List;
import java.util.Optional;

/**
 * ReservationService – Business Layer Interface
 *
 * ARCHITECTURE: Business / Service Layer
 * SOLID: Interface Segregation + Dependency Inversion
 * Defines all reservation business operations independent of persistence
 * details.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public interface ReservationService {

    /**
     * Creates a new reservation after applying all business validation rules.
     * Rules: duplicate number check, valid dates, non-empty fields.
     *
     * @param reservation the Reservation to create
     * @return true if created successfully
     * @throws IllegalArgumentException if business rules are violated
     */
    boolean createReservation(Reservation reservation);

    /**
     * Retrieves all active reservations sorted by reservation number.
     * 
     * @return List<Reservation> (never null; empty list if none)
     */
    List<Reservation> getAllReservations();

    /**
     * Finds a reservation by its unique business key.
     * 
     * @param reservationNumber the business identifier
     * @return Optional<Reservation>
     */
    Optional<Reservation> getReservationByNumber(int reservationNumber);

    /**
     * Searches reservations by guest name (partial match).
     * 
     * @param guestName partial name string
     * @return List<Reservation>
     */
    List<Reservation> searchByGuestName(String guestName);

    /**
     * Cancels (soft-deletes) a reservation by number.
     * 
     * @param reservationNumber the reservation to cancel
     * @return true if cancelled successfully
     */
    boolean cancelReservation(int reservationNumber);

    /**
     * Updates an existing reservation.
     * 
     * @param reservation updated reservation object
     * @return true if updated
     */
    boolean updateReservation(Reservation reservation);
}
