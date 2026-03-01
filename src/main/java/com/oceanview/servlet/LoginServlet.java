package com.oceanview.servlet;

import com.oceanview.model.User;
import com.oceanview.service.facade.ReservationFacade;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

/**
 * LoginServlet – Handles user authentication (Presentation Layer)
 *
 * ARCHITECTURE: Presentation Tier – Servlet
 * HTTP GET → forwards to login.jsp (display form)
 * HTTP POST → authenticates credentials, creates session, redirects
 *
 * SESSION MANAGEMENT:
 * On success: HttpSession stores "loggedInUser" attribute.
 * Session invalidation on logout is handled by LogoutServlet.
 *
 * DESIGN PATTERN USAGE:
 * Calls ReservationFacade.login() — Facade pattern hides service complexity.
 * DAOFactory inside service layer uses Factory pattern for DAO creation.
 *
 * SOLID: SRP – LoginServlet handles ONLY authentication routing.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final ReservationFacade facade = ReservationFacade.getInstance();

    /** GET – Display the login form */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // If already logged in, redirect to menu
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("loggedInUser") != null) {
            response.sendRedirect(request.getContextPath() + "/menu.jsp");
            return;
        }
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    /** POST – Process login credentials */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Optional<User> userOpt = facade.login(username, password);

        if (userOpt.isPresent()) {
            // Create session and store authenticated user
            HttpSession session = request.getSession(true);
            session.setAttribute("loggedInUser", userOpt.get());
            session.setAttribute("username", userOpt.get().getUsername());
            session.setAttribute("userRole", userOpt.get().getRole());
            session.setMaxInactiveInterval(1800); // 30-minute session timeout

            response.sendRedirect(request.getContextPath() + "/menu.jsp");
        } else {
            // Authentication failed – return to login with error
            request.setAttribute("errorMessage", "Invalid username or password. Please try again.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
