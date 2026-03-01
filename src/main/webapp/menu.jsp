<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.oceanview.model.User" %>
        <% User loggedInUser=(User) session.getAttribute("loggedInUser"); if (loggedInUser==null) {
            response.sendRedirect(request.getContextPath() + "/login" ); return; } %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Dashboard – Ocean View Resort</title>
                <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
            </head>

            <body>

                <!-- ===== TOP NAVIGATION ===== -->
                <nav class="topbar">
                    <a class="topbar-brand" href="${pageContext.request.contextPath}/menu.jsp">🌊 Ocean View Resort</a>
                    <div class="topbar-nav">
                        <span style="color:var(--text-muted); font-size:0.85rem;">
                            👤 Welcome, <strong>
                                <%= loggedInUser.getFullName() %>
                            </strong>
                            &nbsp;|&nbsp; Role: <em>
                                <%= loggedInUser.getRole() %>
                            </em>
                        </span>
                        <a href="${pageContext.request.contextPath}/logout">🔓 Logout</a>
                    </div>
                </nav>

                <!-- ===== MAIN CONTENT ===== -->
                <div style="max-width: 1000px; margin: 40px auto; padding: 0 20px;">

                    <div class="glass-card">
                        <div class="page-header">
                            <div class="brand-wave">Management System</div>
                            <h1>🏨 Reservation Dashboard</h1>
                            <p class="subtitle">Ocean View Resort – Galle, Sri Lanka</p>
                        </div>

                        <!-- ===== MENU GRID ===== -->
                        <div class="menu-grid">

                            <a class="menu-card" href="${pageContext.request.contextPath}/reservation">
                                <div class="menu-icon">➕</div>
                                <div class="menu-label">Add Reservation</div>
                                <div class="menu-desc">Register a new guest booking</div>
                            </a>

                            <a class="menu-card" href="${pageContext.request.contextPath}/display">
                                <div class="menu-icon">🔍</div>
                                <div class="menu-label">View Reservation</div>
                                <div class="menu-desc">Look up booking details</div>
                            </a>

                            <a class="menu-card" href="${pageContext.request.contextPath}/billing">
                                <div class="menu-icon">💳</div>
                                <div class="menu-label">Calculate Bill</div>
                                <div class="menu-desc">Compute total stay cost</div>
                            </a>

                            <a class="menu-card" href="${pageContext.request.contextPath}/delete">
                                <div class="menu-icon">🗑️</div>
                                <div class="menu-label">Cancel Reservation</div>
                                <div class="menu-desc">Remove a guest booking</div>
                            </a>

                            <a class="menu-card" href="${pageContext.request.contextPath}/report">
                                <div class="menu-icon">📊</div>
                                <div class="menu-label">All Reservations</div>
                                <div class="menu-desc">Full reservations report</div>
                            </a>

                            <a class="menu-card" href="${pageContext.request.contextPath}/help">
                                <div class="menu-icon">❓</div>
                                <div class="menu-label">Help Guide</div>
                                <div class="menu-desc">Staff usage guidelines</div>
                            </a>

                        </div><!-- end menu-grid -->

                        <!-- ===== INFO FOOTER ===== -->
                        <div class="divider"></div>
                        <div class="text-center text-muted">
                            <small>
                                Room Rates: &nbsp;
                                <span class="room-standard">Standard – Rs. 10,000/night</span> &nbsp;|&nbsp;
                                <span class="room-deluxe">Deluxe – Rs. 15,000/night</span> &nbsp;|&nbsp;
                                <span class="room-suite">Suite – Rs. 25,000/night</span>
                            </small>
                        </div>

                    </div><!-- end glass-card -->
                </div>

            </body>

            </html>