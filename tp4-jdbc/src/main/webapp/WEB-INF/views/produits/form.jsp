<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${empty produit.id ? 'New product' : 'Edit product'}</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>${empty produit.id ? 'New product' : 'Edit product'}</h1>

    <form method="post" action="${ctx}/produits">
        <c:if test="${not empty produit.id}">
            <input type="hidden" name="id" value="<c:out value='${produit.id}'/>">
        </c:if>

        <div>
            <label for="nom">Name *:</label><br>
            <input type="text" id="nom" name="nom" value="<c:out value='${produit.nom}'/>">
            <c:if test="${not empty erreurs.nom}">
                <div class="erreur"><c:out value="${erreurs.nom}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <label for="description">Description:</label><br>
            <input type="text" id="description" name="description" value="<c:out value='${produit.description}'/>">
            <c:if test="${not empty erreurs.description}">
                <div class="erreur"><c:out value="${erreurs.description}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <label for="prix">Price *:</label><br>
            <input type="text" id="prix" name="prix" value="<c:out value='${produit.prix}'/>">
            <c:if test="${not empty erreurs.prix}">
                <div class="erreur"><c:out value="${erreurs.prix}"/></div>
            </c:if>
        </div>
        <br>

        <div>
            <label for="stock">Stock:</label><br>
            <input type="number" id="stock" name="stock" value="<c:out value='${produit.stock}'/>">
            <c:if test="${not empty erreurs.stock}">
                <div class="erreur"><c:out value="${erreurs.stock}"/></div>
            </c:if>
        </div>
        <br>

        <button type="submit">Save</button>
        <a href="${ctx}/produits">Cancel</a>
    </form>
</body>
</html>
