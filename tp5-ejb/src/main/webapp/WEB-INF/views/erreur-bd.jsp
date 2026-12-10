<%@ page contentType="text/html; charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Database error</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Something went wrong</h1>
    <p>Database error or page not found.</p>
    <%
        Object errMsg = request.getAttribute("jakarta.servlet.error.message");
        if (errMsg != null) {
    %>
        <p class="erreur"><%= errMsg %></p>
    <%
        }
    %>
    <a href="<%= request.getContextPath() %>/produits">Back to products</a> |
    <a href="<%= request.getContextPath() %>/dashboard">Dashboard</a>
</body>
</html>
