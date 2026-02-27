package com.oceanview.servlet;

import com.oceanview.model.Reservation;
import com.oceanview.service.facade.ReservationFacade;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

/**
 * DisplayReservationServlet – Retrieves and displays reservation details.
 *
 * HTTP GET → accepts ?resNo=XXXX, fetches from DB, forwards to
 * displayReservation.jsp
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@WebServlet("/display")
public class DisplayReservationServlet extends HttpServlet {

    private final ReservationFacade facade = ReservationFacade.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isLoggedIn(request, response))
            return;
        request.getRequestDispatcher("/displayReservation.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isLoggedIn(request, response))
            return;

        String resNoStr = request.getParameter("resNo");
        if (resNoStr == null || resNoStr.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Please enter a reservation number.");
            request.getRequestDispatcher("/displayReservation.jsp").forward(request, response);
            return;
        }

        try {
            int resNo = Integer.parseInt(resNoStr.trim());
            Optional<Reservation> result = facade.getReservation(resNo);

            if (result.isPresent()) {
                request.setAttribute("reservation", result.get());
            } else {
                request.setAttribute("errorMessage", "No reservation found with number: " + resNo);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Reservation number must be a valid integer.");
        }

        request.getRequestDispatcher("/displayReservation.jsp").forward(request, response);
    }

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
