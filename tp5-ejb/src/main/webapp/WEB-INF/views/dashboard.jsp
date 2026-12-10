<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Welcome <%= request.getAttribute("user") %></h1>
    <ul>
        <li><a href="<%= request.getContextPath() %>/produits">Manage products</a></li>
        <li><a href="<%= request.getContextPath() %>/panier">Cart</a></li>
        <li><a href="<%= request.getContextPath() %>/ventes">Sales history</a></li>
        <li><a href="<%= request.getContextPath() %>/logout">Logout</a></li>
    </ul>
</body>
</html>
