<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.oceanview.model.Bill, com.oceanview.model.Reservation" %>
        <% if (session.getAttribute("loggedInUser")==null) { response.sendRedirect(request.getContextPath() + "/login"
            ); return; } Bill bill=(Bill) request.getAttribute("bill"); %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Calculate Bill – Ocean View Resort</title>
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

                <div style="max-width: 520px; margin: 40px auto; padding: 0 20px;">
                    <div class="glass-card">
                        <div class="page-header">
                            <div class="brand-wave">Billing</div>
                            <h1>💳 Calculate Bill</h1>
                            <p class="subtitle">Compute total stay cost using room pricing strategy</p>
                        </div>

                        <% if (request.getAttribute("errorMessage") !=null) { %>
                            <div class="alert alert-error">⚠ &nbsp;<%= request.getAttribute("errorMessage") %>
                            </div>
                            <% } %>

                                <!-- Bill Input Form -->
                                <form action="${pageContext.request.contextPath}/billing" method="post">
                                    <div class="form-group">
                                        <label for="resNo">Reservation Number</label>
                                        <input type="number" id="resNo" name="resNo"
                                            placeholder="Enter reservation number" required>
                                    </div>
                                    <button type="submit" class="btn btn-primary btn-full">💳 &nbsp;Generate
                                        Bill</button>
                                </form>

                                <!-- Bill Output (shown after calculation) -->
                                <% if (bill !=null) { %>
                                    <div class="divider"></div>
                                    <h3 style="color: var(--ocean-accent); margin-bottom: 16px;">🧾 Bill Summary</h3>
                                    <div class="detail-row">
                                        <span class="detail-label">Reservation No</span>
                                        <span class="detail-value">#<%= bill.getReservationNumber() %></span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Guest Name</span>
                                        <span class="detail-value">
                                            <%= bill.getGuestName() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Room Type</span>
                                        <span class="detail-value">
                                            <%= bill.getRoomType() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Number of Nights</span>
                                        <span class="detail-value">
                                            <%= bill.getNumberOfNights() %>
                                        </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Rate per Night</span>
                                        <span class="detail-value">Rs. <%= String.format("%,.2f",
                                                bill.getRatePerNight()) %></span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Subtotal</span>
                                        <span class="detail-value">Rs. <%= String.format("%,.2f", bill.getSubtotal()) %>
                                                </span>
                                    </div>
                                    <div class="detail-row">
                                        <span class="detail-label">Tax (10%)</span>
                                        <span class="detail-value">Rs. <%= String.format("%,.2f", bill.getTaxAmount())
                                                %></span>
                                    </div>
                                    <div class="bill-total">
                                        <div class="text-muted" style="font-size:0.85rem; margin-bottom: 8px;">TOTAL
                                            AMOUNT DUE</div>
                                        <div class="amount">Rs. <%= String.format("%,.2f", bill.getTotalAmount()) %>
                                        </div>
                                        <div style="color: var(--text-muted); font-size: 0.78rem; margin-top: 8px;">
                                            Generated: <%= bill.getGeneratedAt() %>
                                        </div>
                                    </div>
                                    <div class="mt-20 text-center">
                                        <button onclick="window.print()" class="btn btn-secondary">🖨️ Print
                                            Bill</button>
                                    </div>
                                    <% } %>

                    </div>
                </div>
            </body>

            </html>