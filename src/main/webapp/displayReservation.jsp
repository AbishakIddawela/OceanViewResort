<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.oceanview.model.Reservation" %>
        <% if (session.getAttribute("loggedInUser")==null) { response.sendRedirect(request.getContextPath() + "/login"
            ); return; } Reservation r=(Reservation) request.getAttribute("reservation"); %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>View Reservation – Ocean View Resort</title>
                <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
            </head>

            <body>
                <nav class="topbar">
                    <a class="topbar-brand" href="${pageContext.request.contextPath}/menu.jsp">🌊 Ocean View Resort</a>
                    <div class="topbar-nav">
                        <a href="${pageContext.request.contextPath}/menu.jsp">← Dashboard</a>
                        <a href="${pageContext.request.contextPath}/logout">Logout</a>
                    </div>
                </nav>

                <div style="max-width: 540px; margin: 40px auto; padding: 0 20px;">
                    <div class="glass-card">
                        <div class="page-header">
                            <div class="brand-wave">Guest Lookup</div>
                            <h1>🔍 View Reservation</h1>
                            <p class="subtitle">Retrieve booking details by reservation number</p>
                        </div>

                        <% if (request.getAttribute("errorMessage") !=null) { %>
                            <div class="alert alert-error">⚠ &nbsp;<%= request.getAttribute("errorMessage") %>
                            </div>
                            <% } %>

                                <!-- Search Form -->
                                <form action="${pageContext.request.contextPath}/display" method="post">
                                    <div class="form-group">
                                        <label for="resNo">Reservation Number</label>
                                        <input type="number" id="resNo" name="resNo"
                                            placeholder="Enter reservation number" required>
                                    </div>
                                    <button type="submit" class="btn btn-primary btn-full">🔍 &nbsp;Find
                                        Reservation</button>
                                </form>

                                <!-- Reservation Details (shown after search) -->
                                <% if (r !=null) { %>
                                    <div class="divider"></div>
                                    <h3 style="color: var(--ocean-accent); margin-bottom: 20px;">📋 Reservation Details
                                    </h3>
                                    <div class="detail-row">
                                        <span class="detail-label">Reservation No</span>
                                        <span class="detail-value">#<%= r.getReservationNumber() %></span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Guest Name</span>
                                        <span class="detail-value">
                                            <%= r.getGuestName() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Address</span>
                                        <span class="detail-value">
                                            <%= r.getAddress() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Contact</span>
                                        <span class="detail-value">
                                            <%= r.getContactNumber() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Room Type</span>
                                        <span class="detail-value">
                                            <%= r.getRoomType() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Check-in</span>
                                        <span class="detail-value">
                                            <%= r.getCheckInDate() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Check-out</span>
                                        <span class="detail-value">
                                            <%= r.getCheckOutDate() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Status</span>
                                        <span class="detail-value">
                                            <span class="badge badge-<%= r.getStatus().toLowerCase() %>">
                                                <%= r.getStatus() %>
                                            </span>
                                        </span>
                                    </div>
                                    <div class="mt-20">
                                        <a href="${pageContext.request.contextPath}/billing" class="btn btn-secondary">
                                            💳 Calculate Bill
                                        </a>
                                    </div>
                                    <% } %>

                    </div>
                </div>
            </body>

            </html>