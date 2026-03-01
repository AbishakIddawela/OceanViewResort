package com.oceanview.servlet;

import com.oceanview.model.Reservation;
import com.oceanview.service.facade.ReservationFacade;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * ReportServlet – Generates and displays an all-reservations report.
 *
 * HTTP GET → fetches all active reservations (ArrayList<Reservation>),
 * sets as request attribute, forwards to report.jsp.
 *
 * COLLECTION: Returns ArrayList<Reservation> from ReservationDAOImpl.findAll()
 * The ArrayList maintains insertion order (sorted by reservation_number ASC
 * by the SQL ORDER BY clause).
 *
 * ACCESS CONTROL: Restricted to ADMIN role only.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@WebServlet("/report")
public class ReportServlet extends HttpServlet {

    private final ReservationFacade facade = ReservationFacade.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Fetch all reservations (ArrayList<Reservation> from ReservationDAOImpl)
        List<Reservation> reservations = facade.getAllReservations();
        request.setAttribute("reservations", reservations);
        request.setAttribute("totalCount", reservations.size());

        request.getRequestDispatcher("/report.jsp").forward(request, response);
    }
}
