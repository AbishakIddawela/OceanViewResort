<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <% if (session.getAttribute("loggedInUser")==null) { response.sendRedirect(request.getContextPath() + "/login" );
        return; } %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Help Guide – Ocean View Resort</title>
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
            <div style="max-width: 700px; margin: 40px auto; padding: 0 20px;">
                <div class="glass-card">
                    <div class="page-header">
                        <div class="brand-wave">Staff Guide</div>
                        <h1>❓ Help Section</h1>
                        <p class="subtitle">System usage guidelines for Ocean View Resort staff</p>
                    </div>

                    <div class="alert alert-info">ℹ Read each section carefully before using the system.</div>

                    <h3 style="color: var(--ocean-accent); margin-bottom: 12px;">🔐 1. Login</h3>
                    <p class="text-muted mb-20">Use your assigned username and password. Default admin: <strong>admin /
                            admin123</strong>. Contact the system administrator if access is denied.</p>

                    <h3 style="color: var(--ocean-accent); margin-bottom: 12px;">➕ 2. Adding a Reservation</h3>
                    <p class="text-muted mb-20">Navigate to <em>Add Reservation</em> from the dashboard. Reservation
                        numbers must be unique. Dates must be in YYYY-MM-DD format. Check-out must be after check-in.
                    </p>

                    <h3 style="color: var(--ocean-accent); margin-bottom: 12px;">🔍 3. Viewing a Reservation</h3>
                    <p class="text-muted mb-20">Enter the reservation number in <em>View Reservation</em>. The system
                        will display all guest and booking details.</p>

                    <h3 style="color: var(--ocean-accent); margin-bottom: 12px;">💳 4. Calculating the Bill</h3>
                    <p class="text-muted mb-20">Enter the reservation number in <em>Calculate Bill</em>. The system
                        automatically applies the correct room rate and computes the total including 10% tax.</p>

                    <h3 style="color: var(--ocean-accent); margin-bottom: 12px;">🗑️ 5. Cancelling a Reservation</h3>
                    <p class="text-muted mb-20">Enter the reservation number to cancel. The booking is soft-deleted
                        (status set to CANCELLED) and the record is preserved for audit purposes.</p>

                    <div class="divider"></div>

                    <h3 style="color: var(--ocean-accent); margin-bottom: 12px;">🏨 Room Rates</h3>
                    <div class="detail-row">
                        <span class="detail-label room-standard">Standard</span>
                        <span class="detail-value">Rs. 10,000 per night</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-label room-deluxe">Deluxe</span>
                        <span class="detail-value">Rs. 15,000 per night</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-label room-suite">Suite</span>
                        <span class="detail-value">Rs. 25,000 per night</span>
                    </div>

                    <div class="divider"></div>
                    <p class="text-center text-muted">For technical issues, contact the IT administrator.<br>Ocean View
                        Resort – Galle, Sri Lanka</p>
                </div>
            </div>
        </body>

        </html>