<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <% if (session.getAttribute("loggedInUser")==null) { response.sendRedirect(request.getContextPath() + "/login" );
        return; } String success=request.getParameter("success"); String resNo=request.getParameter("resNo"); %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Add Reservation – Ocean View Resort</title>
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
                        <div class="brand-wave">New Booking</div>
                        <h1>➕ Add Reservation</h1>
                        <p class="subtitle">Register a new guest and room booking</p>
                    </div>

                    <!-- SUCCESS / ERROR ALERTS -->
                    <% if ("true".equals(success)) { %>
                        <div class="alert alert-success">
                            ✅ &nbsp;Reservation #<%= resNo %> added successfully!
                        </div>
                        <% } %>
                            <% if (request.getAttribute("errorMessage") !=null) { %>
                                <div class="alert alert-error">
                                    ⚠ &nbsp;<%= request.getAttribute("errorMessage") %>
                                </div>
                                <% } %>

                                    <!-- RESERVATION FORM -->
                                    <form action="${pageContext.request.contextPath}/reservation" method="post"
                                        novalidate>

                                        <div class="form-group">
                                            <label for="resNo">Reservation Number *</label>
                                            <input type="number" id="resNo" name="resNo" placeholder="e.g. 1004"
                                                required min="1">
                                        </div>

                                        <div class="form-group">
                                            <label for="guestName">Guest Name *</label>
                                            <input type="text" id="guestName" name="guestName"
                                                placeholder="Full name of guest" required>
                                        </div>

                                        <div class="form-group">
                                            <label for="address">Address *</label>
                                            <input type="text" id="address" name="address"
                                                placeholder="Guest home address" required>
                                        </div>

                                        <div class="form-group">
                                            <label for="contact">Contact Number *</label>
                                            <input type="tel" id="contact" name="contact" placeholder="e.g. 0771234567"
                                                required pattern="[0-9]{10,15}" title="10-15 digit phone number">
                                        </div>

                                        <div class="form-group">
                                            <label for="roomType">Room Type *</label>
                                            <select id="roomType" name="roomType" required>
                                                <option value="">-- Select Room Type --</option>
                                                <option value="Standard">Standard (Rs. 10,000/night)</option>
                                                <option value="Deluxe">Deluxe (Rs. 15,000/night)</option>
                                                <option value="Suite">Suite (Rs. 25,000/night)</option>
                                            </select>
                                        </div>

                                        <div class="form-group">
                                            <label for="checkIn">Check-in Date *</label>
                                            <input type="date" id="checkIn" name="checkIn" required>
                                        </div>

                                        <div class="form-group">
                                            <label for="checkOut">Check-out Date *</label>
                                            <input type="date" id="checkOut" name="checkOut" required>
                                        </div>

                                        <div class="mt-20">
                                            <button type="submit" class="btn btn-primary btn-full">
                                                🏨 &nbsp;Add Reservation
                                            </button>
                                        </div>

                                    </form>

                </div>
            </div>

            <script>
                // Set minimum date for check-in to today
                const today = new Date().toISOString().split('T')[0];
                document.getElementById('checkIn').min = today;
                document.getElementById('checkOut').min = today;

                // Ensure check-out is always after check-in
                document.getElementById('checkIn').addEventListener('change', function () {
                    document.getElementById('checkOut').min = this.value;
                });
            </script>
        </body>

        </html>