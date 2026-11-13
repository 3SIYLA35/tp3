<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Tableau de bord</title>
</head>
<body>

    <h1>Bienvenue <c:out value="${user}" /></h1>

    <nav>
        <ul>
            <li>
                <a href="produits">Gestion des produits</a>
            </li>
            <li>
                <a href="logout">Se déconnecter</a>
            </li>
        </ul>
    </nav>

</body>
</html>