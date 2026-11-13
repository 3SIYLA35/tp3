<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../header.jsp" %>

<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${empty produit.id ? 'Nouveau produit' : 'Modifier le produit'}</title>
    <style>
        .error { color: red; font-size: 0.85em; }
    </style>
</head>
<body>
    <h1>${empty produit.id ? 'Nouveau produit' : 'Modifier le produit'}</h1>

    <form action="produits" method="post">
        <c:if test="${not empty produit.id}">
            <input type="hidden" name="id" value="${produit.id}">
        </c:if>

        <div>
            <label for="nom">Nom :</label><br>
            <input type="text" id="nom" name="nom" value="<c:out value="${produit.nom}"/>">
            <c:if test="${not empty erreurs.nom}">
                <div class="error"><c:out value="${erreurs.nom}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <label for="description">Description :</label><br>
            <textarea id="description" name="description"><c:out value="${produit.description}"/></textarea>
            <c:if test="${not empty erreurs.description}">
                <div class="error"><c:out value="${erreurs.description}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <label for="prix">Prix :</label><br>
            <input type="text" id="prix" name="prix" value="<c:out value="${produit.prix}"/>">
            <c:if test="${not empty erreurs.prix}">
                <div class="error"><c:out value="${erreurs.prix}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <label for="stock">Stock :</label><br>
            <input type="number" id="stock" name="stock" value="<c:out value="${produit.stock}"/>">
            <c:if test="${not empty erreurs.stock}">
                <div class="error"><c:out value="${erreurs.stock}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <button type="submit">${empty produit.id ? 'Créer' : 'Enregistrer'}</button>
            <a href="/produits">Annuler</a>
        </div>
    </form>
</body>
</html>