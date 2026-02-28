package com.oceanview.servlet;

import com.oceanview.model.Bill;
import com.oceanview.model.Reservation;
import com.oceanview.service.facade.ReservationFacade;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

/**
 * BillingServlet – Computes and displays the bill for a reservation.
 *
 * HTTP POST → accepts resNo, retrieves reservation, computes Bill via
 * BillingService (Strategy pattern), forwards to bill.jsp.
 *
 * DESIGN PATTERN CHAIN:
 * BillingServlet → ReservationFacade → BillingServiceImpl → BillingStrategy
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@WebServlet("/billing")
public class BillingServlet extends HttpServlet {

    private final ReservationFacade facade = ReservationFacade.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isLoggedIn(request, response))
            return;
        request.getRequestDispatcher("/bill.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isLoggedIn(request, response))
            return;

        String resNoStr = request.getParameter("resNo");
        if (resNoStr == null || resNoStr.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Please enter a reservation number.");
            request.getRequestDispatcher("/bill.jsp").forward(request, response);
            return;
        }

        try {
            int resNo = Integer.parseInt(resNoStr.trim());

            // Retrieve reservation
            Optional<Reservation> resOpt = facade.getReservation(resNo);
            if (resOpt.isEmpty()) {
                request.setAttribute("errorMessage", "No reservation found with number: " + resNo);
                request.getRequestDispatcher("/bill.jsp").forward(request, response);
                return;
            }

            // Compute bill using Facade → BillingService → Strategy pattern
            Bill bill = facade.computeBill(resOpt.get());
            request.setAttribute("bill", bill);
            request.setAttribute("reservation", resOpt.get());

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Reservation number must be a valid integer.");
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
        }

        request.getRequestDispatcher("/bill.jsp").forward(request, response);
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
