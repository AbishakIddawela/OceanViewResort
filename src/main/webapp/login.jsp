<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Login – Ocean View Resort</title>
        <meta name="description" content="Secure staff login for Ocean View Resort Reservation System">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <style>
            body {
                background-image: url('images/img5.jpg');
                background-size: cover;
                background-position: center;
                background-attachment: fixed;
            }

            .login-wrapper {
                min-height: 100vh;
                display: flex;
                justify-content: center;
                align-items: center;
                background: rgba(10, 22, 40, 0.72);
                padding: 20px;
            }

            .login-card {
                width: 100%;
                max-width: 420px;
            }

            .logo-icon {
                font-size: 3rem;
                margin-bottom: 8px;
                animation: pulse 2s ease infinite;
            }

            @keyframes pulse {

                0%,
                100% {
                    transform: scale(1)
                }

                50% {
                    transform: scale(1.05)
                }
            }
        </style>
    </head>

    <body>
        <div class="login-wrapper">
            <div class="glass-card login-card">

                <div class="page-header">
                    <div class="logo-icon">🌊</div>
                    <div class="brand-wave">Ocean View Resort</div>
                    <h1>Staff Login</h1>
                    <p class="subtitle">Galle, Sri Lanka – Reservation Management System</p>
                </div>

                <!-- ======= ALERTS ======= -->
                <% if (request.getParameter("logout") !=null) { %>
                    <div class="alert alert-info">✓ &nbsp;You have been safely logged out.</div>
                    <% } %>
                        <% if (request.getAttribute("errorMessage") !=null) { %>
                            <div class="alert alert-error">⚠ &nbsp;<%= request.getAttribute("errorMessage") %>
                            </div>
                            <% } %>

                                <!-- ======= LOGIN FORM ======= -->
                                <form action="${pageContext.request.contextPath}/login" method="post" novalidate>

                                    <div class="form-group">
                                        <label for="username">Username</label>
                                        <input type="text" id="username" name="username"
                                            placeholder="Enter your username" required autofocus>
                                    </div>

                                    <div class="form-group">
                                        <label for="password">Password</label>
                                        <input type="password" id="password" name="password"
                                            placeholder="Enter your password" required>
                                    </div>

                                    <div class="mt-20">
                                        <button type="submit" class="btn btn-primary btn-full" id="loginBtn">
                                            🔐 &nbsp;Sign In
                                        </button>
                                    </div>

                                </form>

                                <div class="text-center text-muted mt-20">
                                    <small>Default credentials: <strong>admin</strong> /
                                        <strong>admin123</strong></small>
                                </div>

            </div>
        </div>

        <script>
            // Animate button click feedback
            document.getElementById('loginBtn').addEventListener('click', function () {
                this.textContent = '⏳  Signing in...';
                this.disabled = true;
            });
        </script>
    </body>

    </html>