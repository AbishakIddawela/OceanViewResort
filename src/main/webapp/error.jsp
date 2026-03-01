<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Error – Ocean View Resort</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <div class="page-overlay">
            <div class="glass-card" style="max-width: 440px; text-align: center;">
                <div style="font-size: 4rem; margin-bottom: 16px; animation: pulse 2s ease infinite;">⚠️</div>
                <h1 style="font-size: 1.6rem; margin-bottom: 8px;">Something went wrong</h1>
                <p class="text-muted mb-20">
                    <% Integer code=(Integer) request.getAttribute("javax.servlet.error.status_code"); if (code !=null
                        && code==404) { %>
                        Page not found (404). The resource you requested does not exist.
                        <% } else { %>
                            An unexpected error occurred. Please try again.
                            <% } %>
                </p>
                <a href="${pageContext.request.contextPath}/menu.jsp" class="btn btn-primary">← Return to Dashboard</a>
            </div>
        </div>
        <style>
            @keyframes pulse {

                0%,
                100% {
                    transform: scale(1)
                }

                50% {
                    transform: scale(1.1)
                }
            }
        </style>
    </body>

    </html>