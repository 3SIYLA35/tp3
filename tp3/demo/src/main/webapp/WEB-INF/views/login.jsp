<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ include file="header.jsp" %>

<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    
    <h1>Connexion a l'application</h1>
    <c:if test="${not empty erreur}">
        <p style="color: red;"><c:out value="${erreur}"/></p>
    </c:if>
    <form action="login" method="post">
        <div>
            <label for="username">Nom utilisateur :</label>
            <input type="text" id="username" name="username" value="${username}" required>
        </div>
        <div>
            <label for="password">Mot de passe :</label>
            <input type="password" id="password" name="password" required>
        </div>
        <div>
          <button type="submit">Se connecter</button>
        </div>
    </form>
</body>
</html>