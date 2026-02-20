package com.oceanview.dao.impl;

import com.oceanview.dao.RoomDAO;
import com.oceanview.model.Room;
import com.oceanview.util.DBConnectionPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * RoomDAOImpl – JDBC Implementation of RoomDAO
 *
 * COLLECTION: ArrayList<Room> – stores all room types fetched from DB.
 * Room data is relatively static, making ArrayList appropriate.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class RoomDAOImpl implements RoomDAO {

    private static final Logger logger = Logger.getLogger(RoomDAOImpl.class.getName());
    private final DBConnectionPool dbPool;

    private static final String SQL_FIND_ALL  = "SELECT * FROM rooms ORDER BY rate_per_night ASC";
    private static final String SQL_FIND_TYPE = "SELECT * FROM rooms WHERE room_type = ?";
    private static final String SQL_GET_RATE  = "SELECT rate_per_night FROM rooms WHERE room_type = ?";

    public RoomDAOImpl() {
        this.dbPool = DBConnectionPool.getInstance();
    }

    @Override
    public List<Room> findAll() {
        List<Room> rooms = new ArrayList<>();   // ArrayList: ordered by rate, dynamic
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rooms.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching rooms.", e);
            throw new RuntimeException("Database error fetching room types.", e);
        }
        return rooms;
    }

    @Override
    public Optional<Room> findByType(String roomType) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_TYPE)) {

            ps.setString(1, roomType);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapResultSet(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error finding room type: " + roomType, e);
            throw new RuntimeException("Database error finding room type.", e);
        }
        return Optional.empty();
    }

    @Override
    public double getRateByType(String roomType) {
        try (Connection conn = dbPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_GET_RATE)) {

            ps.setString(1, roomType);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble("rate_per_night");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting rate for: " + roomType, e);
        }
        return 10000.0;  // Default to Standard rate as fallback
    }

    private Room mapResultSet(ResultSet rs) throws SQLException {
        Room room = new Room();
        room.setId           (rs.getInt    ("id"));
        room.setRoomType     (rs.getString ("room_type"));
        room.setRatePerNight (rs.getDouble ("rate_per_night"));
        room.setDescription  (rs.getString ("description"));
        room.setMaxOccupancy (rs.getInt    ("max_occupancy"));
        room.setAvailable    (rs.getBoolean("is_available"));
        return room;
    }
}
