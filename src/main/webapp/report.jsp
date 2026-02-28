<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.oceanview.model.Reservation, java.util.List" %>
        <% if (session.getAttribute("loggedInUser")==null) { response.sendRedirect(request.getContextPath() + "/login"
            ); return; } List<Reservation> reservations = (List<Reservation>) request.getAttribute("reservations");
                int totalCount = reservations != null ? reservations.size() : 0;
                %>
                <!DOCTYPE html>
                <html lang="en">

                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>All Reservations – Ocean View Resort</title>
                    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
                </head>

                <body>
                    <nav class="topbar">
                        <a class="topbar-brand" href="${pageContext.request.contextPath}/menu.jsp">🌊 Ocean View
                            Resort</a>
                        <div class="topbar-nav">
                            <a href="${pageContext.request.contextPath}/menu.jsp">← Dashboard</a>
                            <a href="${pageContext.request.contextPath}/logout">Logout</a>
                        </div>
                    </nav>
                    <div style="max-width: 1100px; margin: 40px auto; padding: 0 20px;">
                        <div class="glass-card">
                            <div class="page-header">
                                <div class="brand-wave">System Report</div>
                                <h1>📊 All Reservations</h1>
                                <p class="subtitle">Total active reservations: <strong>
                                        <%= totalCount %>
                                    </strong></p>
                            </div>

                            <% if (reservations==null || reservations.isEmpty()) { %>
                                <div class="alert alert-info">ℹ No active reservations found in the system.</div>
                                <% } else { %>
                                    <div style="overflow-x: auto;">
                                        <table class="data-table">
                                            <thead>
                                                <tr>
                                                    <th>#</th>
                                                    <th>Res. No</th>
                                                    <th>Guest Name</th>
                                                    <th>Room Type</th>
                                                    <th>Check-in</th>
                                                    <th>Check-out</th>
                                                    <th>Status</th>
                                                    <th>Total (Rs.)</th>
                                                    <th>Actions</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <% int i=1; for (Reservation r : reservations) { %>
                                                    <tr>
                                                        <td>
                                                            <%= i++ %>
                                                        </td>
                                                        <td><strong>#<%= r.getReservationNumber() %></strong></td>
                                                        <td>
                                                            <%= r.getGuestName() %>
                                                        </td>
                                                        <td><span class="room-<%= r.getRoomType().toLowerCase() %>">
                                                                <%= r.getRoomType() %>
                                                            </span></td>
                                                        <td>
                                                            <%= r.getCheckInDate() %>
                                                        </td>
                                                        <td>
                                                            <%= r.getCheckOutDate() %>
                                                        </td>
                                                        <td><span
                                                                class="badge badge-<%= r.getStatus().toLowerCase() %>">
                                                                <%= r.getStatus() %>
                                                            </span></td>
                                                        <td>
                                                            <%= String.format("%,.2f", r.getTotalAmount()) %>
                                                        </td>
                                                        <td>
                                                            <a href="${pageContext.request.contextPath}/billing?direct=<%= r.getReservationNumber() %>"
                                                                class="btn btn-secondary"
                                                                style="padding:6px 12px; font-size:0.8rem;">💳 Bill</a>
                                                        </td>
                                                    </tr>
                                                    <% } %>
                                            </tbody>
                                        </table>
                                    </div>
                                    <% } %>

                        </div>
                    </div>
                </body>

                </html>