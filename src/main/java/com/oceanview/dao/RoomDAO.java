package com.oceanview.dao;

import com.oceanview.model.Room;
import java.util.List;
import java.util.Optional;

/**
 * RoomDAO – Data Access Object Interface for room type data.
 *
 * ARCHITECTURE: Data Access Layer
 * COLLECTION: Returns List<Room> (ArrayList) for all rooms.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public interface RoomDAO {

    /**
     * Returns all room types with their nightly rates.
     * @return ArrayList<Room> – ordered list of all rooms
     */
    List<Room> findAll();

    /**
     * Finds a specific room by its type name.
     * @param roomType e.g. "Standard", "Deluxe", "Suite"
     * @return Optional<Room>
     */
    Optional<Room> findByType(String roomType);

    /**
     * Returns the nightly rate for the given room type.
     * @param roomType the room type string
     * @return rate per night in LKR (Rs.)
     */
    double getRateByType(String roomType);
}
