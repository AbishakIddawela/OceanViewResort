package com.oceanview.dao;

import com.oceanview.model.Reservation;
import java.util.List;
import java.util.Optional;

/**
 * ReservationDAO – Data Access Object Interface
 *
 * DESIGN PATTERN: DAO Pattern (Data Access Object)
 * ARCHITECTURE: Data Access Layer – abstracts all JDBC operations for reservations.
 *
 * SOLID PRINCIPLES:
 *  - Interface Segregation: Only reservation-specific operations are defined.
 *  - Dependency Inversion: Service layer depends on this interface, NOT the
 *    concrete ReservationDAOImpl. This allows swapping implementations (e.g.,
 *    switching from MySQL to PostgreSQL) without touching the service layer.
 *
 * ACADEMIC JUSTIFICATION:
 * Defining a DAO interface first (TDD principle) separates contract from
 * implementation. The Factory pattern (DAOFactory) creates the concrete
 * instance, further decoupling the layers.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public interface ReservationDAO {

    /**
     * Persists a new Reservation record to the database.
     *
     * @param reservation the Reservation object to save
     * @return true if insertion was successful
     */
    boolean save(Reservation reservation);

    /**
     * Retrieves all reservations ordered by reservation_number (ascending).
     * Returns an ArrayList to maintain ordered result set.
     *
     * @return List of all Reservation objects; empty list if none found
     */
    List<Reservation> findAll();

    /**
     * Finds a single reservation by its unique business key.
     *
     * @param reservationNumber the unique reservation number
     * @return Optional containing the Reservation if found, or empty
     */
    Optional<Reservation> findByReservationNumber(int reservationNumber);

    /**
     * Searches reservations by guest name (case-insensitive partial match).
     *
     * @param guestName partial or full guest name
     * @return List of matching Reservation objects
     */
    List<Reservation> findByGuestName(String guestName);

    /**
     * Updates an existing reservation record (all fields).
     *
     * @param reservation the updated Reservation object
     * @return true if update was successful
     */
    boolean update(Reservation reservation);

    /**
     * Deletes a reservation record by its business key.
     *
     * @param reservationNumber the reservation number to delete
     * @return true if deletion was successful
     */
    boolean deleteByReservationNumber(int reservationNumber);

    /**
     * Checks whether a reservation number already exists in the database.
     * Used for duplicate validation in the service layer.
     *
     * @param reservationNumber the reservation number to check
     * @return true if the number already exists
     */
    boolean existsByReservationNumber(int reservationNumber);
}
