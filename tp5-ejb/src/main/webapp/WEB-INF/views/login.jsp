<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Login</h1>
    <%
        String erreur = (String) request.getAttribute("erreur");
        String loginSaisi = (String) request.getAttribute("loginSaisi");
        if (erreur != null) {
    %>
        <p class="erreur"><%= erreur %></p>
    <%
        }
    %>
    <form method="post" action="<%= request.getContextPath() %>/login">
        <div>
            <label for="login">Username:</label>
            <input type="text" id="login" name="login" value="<%= loginSaisi != null ? loginSaisi : "" %>" required>
        </div>
        <br>
        <div>
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <br>
        <button type="submit">Sign in</button>
    </form>
</body>
</html>
