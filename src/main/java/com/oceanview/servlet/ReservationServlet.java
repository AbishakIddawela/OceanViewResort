package com.oceanview.servlet;

import com.oceanview.model.Reservation;
import com.oceanview.service.facade.ReservationFacade;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.logging.Logger;

/**
 * ReservationServlet – Handles Add Reservation operations (Presentation Layer)
 *
 * HTTP GET → forwards to reservation.jsp (display blank form)
 * HTTP POST → validates input, creates Reservation via Facade, redirects
 *
 * VALIDATION: Server-side validation (in addition to HTML5 client-side):
 * - All required fields non-empty
 * - Valid date format (LocalDate.parse)
 * - check-out after check-in
 * - Contact number format (10+ digits)
 *
 * SESSION GUARD: Any non-authenticated request is redirected to login.jsp.
 *
 * DESIGN PATTERN USAGE: ReservationFacade → ReservationService → DAO → DB
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@WebServlet("/reservation")
public class ReservationServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(ReservationServlet.class.getName());
    private final ReservationFacade facade = ReservationFacade.getInstance();

    /** GET – Show add reservation form */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isLoggedIn(request, response))
            return;
        request.getRequestDispatcher("/reservation.jsp").forward(request, response);
    }

    /** POST – Process form submission */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isLoggedIn(request, response))
            return;

        try {
            // ============================================================
            // 1. Extract and trim form parameters
            // ============================================================
            String resNoStr = request.getParameter("resNo").trim();
            String guestName = request.getParameter("guestName").trim();
            String address = request.getParameter("address").trim();
            String contact = request.getParameter("contact").trim();
            String roomType = request.getParameter("roomType").trim();
            String checkInStr = request.getParameter("checkIn").trim();
            String checkOutStr = request.getParameter("checkOut").trim();

            // ============================================================
            // 2. Server-side validation
            // ============================================================
            if (resNoStr.isEmpty() || guestName.isEmpty() || address.isEmpty() ||
                    contact.isEmpty() || roomType.isEmpty() || checkInStr.isEmpty() || checkOutStr.isEmpty()) {
                request.setAttribute("errorMessage", "All fields are required.");
                request.getRequestDispatcher("/reservation.jsp").forward(request, response);
                return;
            }

            int resNo = Integer.parseInt(resNoStr);
            LocalDate checkIn = LocalDate.parse(checkInStr);
            LocalDate checkOut = LocalDate.parse(checkOutStr);

            // ============================================================
            // 3. Build Reservation model object
            // ============================================================
            Reservation reservation = new Reservation(
                    resNo, guestName, address, contact, roomType, checkIn, checkOut);

            // Set creator from session
            HttpSession session = request.getSession(false);
            if (session != null) {
                reservation.setCreatedBy((String) session.getAttribute("username"));
            }

            // ============================================================
            // 4. Delegate to Facade (→ Service → DAO → DB)
            // ============================================================
            boolean success = facade.addReservation(reservation);

            if (success) {
                request.setAttribute("successMessage",
                        "Reservation #" + resNo + " for " + guestName + " added successfully!");
                response.sendRedirect(request.getContextPath() +
                        "/reservation?success=true&resNo=" + resNo);
            } else {
                request.setAttribute("errorMessage", "Failed to save reservation. Please try again.");
                request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            }

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Reservation number must be a valid integer.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
        } catch (DateTimeParseException e) {
            request.setAttribute("errorMessage", "Invalid date format. Use YYYY-MM-DD.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
        } catch (IllegalArgumentException e) {
            // Business rule violation from ReservationServiceImpl
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
        } catch (Exception e) {
            logger.severe("Unexpected error in ReservationServlet: " + e.getMessage());
            request.setAttribute("errorMessage", "System error. Please contact the administrator.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
        }
    }

    /** Checks session and redirects to login if not authenticated */
    private boolean isLoggedIn(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        return true;
    }
}
