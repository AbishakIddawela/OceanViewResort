package com.oceanview.factory;

import com.oceanview.dao.ReservationDAO;
import com.oceanview.dao.RoomDAO;
import com.oceanview.dao.UserDAO;
import com.oceanview.dao.impl.ReservationDAOImpl;
import com.oceanview.dao.impl.RoomDAOImpl;
import com.oceanview.dao.impl.UserDAOImpl;

import java.util.HashMap;
import java.util.Map;

/**
 * DAOFactory – Factory Pattern for DAO object creation.
 *
 * <p>
 * Design Pattern: Creational → Factory Method.
 * </p>
 * <p>
 * Justification: Decouples Servlet/Service layers from concrete DAO
 * implementations.
 * Adheres to the Dependency Inversion Principle – callers depend on interfaces,
 * not on {@code new ReservationDAOImpl()}. Switching persistence technology
 * (e.g.,
 * MySQL → PostgreSQL) requires changes only here.
 * </p>
 *
 * <p>
 * Collection: {@code HashMap<String, Object>} stores pre-instantiated DAO
 * singletons.
 * O(1) average retrieval – optimal for frequent HTTP request handling.
 * </p>
 *
 * @author Ocean View Resort Dev Team
 * @version 1.0.0
 */
public class DAOFactory {

    /** HashMap registry: maps DAO type key → shared stateless DAO instance. */
    private static final Map<String, Object> registry = new HashMap<>();

    static {
        registry.put("reservation", new ReservationDAOImpl());
        registry.put("user", new UserDAOImpl());
        registry.put("room", new RoomDAOImpl());
    }

    public static ReservationDAO getReservationDAO() {
        return (ReservationDAO) registry.get("reservation");
    }

    public static UserDAO getUserDAO() {
        return (UserDAO) registry.get("user");
    }

    public static RoomDAO getRoomDAO() {
        return (RoomDAO) registry.get("room");
    }

    private DAOFactory() {
    }
}
