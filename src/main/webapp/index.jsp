<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Ocean View Resort – Reservation System</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <% // Session check – redirect to login if not authenticated if (session==null ||
            session.getAttribute("loggedInUser")==null) { response.sendRedirect(request.getContextPath() + "/login" );
            return; } response.sendRedirect(request.getContextPath() + "/menu.jsp" ); %>
    </body>

    </html>