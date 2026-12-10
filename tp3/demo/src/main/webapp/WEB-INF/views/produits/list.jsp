<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../header.jsp" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Catalogue de produits</title>
</head>
<body>
    <h1>Catalogue de produits</h1>

    <c:if test="${not empty sessionScope.flash}">
        <p style="color: green; font-weight: bold;"><c:out value="${sessionScope.flash}"/></p>
        <c:remove var="flash" scope="session"/>
    </c:if>

    <p>
        <a href="produits?action=new">Ajouter un produit</a>
    </p>

    <c:if test="${empty produits}">
        <p>Aucun produit</p>
    </c:if>

    <form action="produits" method="get">
        <input type="hidden" name="action" value="rechercher">
        
        <label for="motCle">Recherche :</label>
        <input type="text" id="motCle" name="motCle" value="${param.motCle}">
        
        <label for="tri">Trier par :</label>
        <select id="tri" name="tri">
            <option value="nom" ${param.tri == 'nom' ? 'selected' : ''}>Nom (A-Z)</option>
            <option value="prix" ${param.tri == 'prix' ? 'selected' : ''}>Prix croissant</option>
            <option value="prix_desc" ${param.tri == 'prix_desc' ? 'selected' : ''}>Prix décroissant</option>
            <option value="stock" ${param.tri == 'stock' ? 'selected' : ''}>Stock</option>
        </select>
        
        <button type="submit">Filtrer</button>
    </form>
    <c:if test="${not empty produits}">
        <table border="1" cellpadding="8" cellspacing="0">
            <tr>
                <th>Nom</th>
                <th>Description</th>
                <th>Prix</th>
                <th>Stock</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="p" items="${produits}">
                <tr>
                    <td><c:out value="${p.nom}"/></td>
                    <td><c:out value="${p.description}"/></td>
                    <td>
                        <fmt:formatNumber value="${p.prix}" type="number" minFractionDigits="2" maxFractionDigits="2"/> DH
                    </td>
                    <td <c:if test="${p.stock == 0}">style="color: red; font-weight: bold;"</c:if>>
                        <c:out value="${p.stock}"/>
                    </td>
                    <td>
                        <a href="produits?action=edit&id=${p.id}">Éditer</a>
                        |
                        <form action="produits" method="post" style="display:inline;" onsubmit="return confirm('Confirmer la suppression ?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="id" value="${p.id}">
                            <button type="submit" style="background:none;border:none;color:red;cursor:pointer;padding:0;text-decoration:underline;">Supprimer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

    <p style="margin-top: 20px;">
        <a href="dashboard">Retour au tableau de bord</a>
    </p>
</body>
</html>