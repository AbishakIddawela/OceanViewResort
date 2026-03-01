package com.oceanview.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * LogoutServlet – Safely invalidates the user session (Presentation Layer)
 *
 * ARCHITECTURE: Presentation Tier – Servlet
 * HTTP GET → invalidates HttpSession and redirects to login page.
 *
 * SECURITY: Session invalidation ensures no lingering session data can
 * be exploited after the user logs out (Session Fixation prevention).
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate(); // Destroy session and all stored attributes
        }
        // Redirect to login page with logout confirmation message
        response.sendRedirect(request.getContextPath() + "/login?logout=true");
    }
}
