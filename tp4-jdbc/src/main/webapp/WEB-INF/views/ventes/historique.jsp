<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sales history</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Sales history</h1>
    <a href="${ctx}/produits">Back to products</a> |
    <a href="${ctx}/dashboard">Dashboard</a>

    <c:choose>
        <c:when test="${empty ventes}">
            <p>No sales yet.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Date</th>
                        <th>Product</th>
                        <th>Qty</th>
                        <th>Unit price</th>
                        <th>Total</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="v" items="${ventes}">
                        <tr>
                            <td><c:out value="${v.id}"/></td>
                            <td><c:out value="${v.dateVente}"/></td>
                            <td><c:out value="${v.produitNom}"/></td>
                            <td><c:out value="${v.quantite}"/></td>
                            <td><fmt:formatNumber value="${v.prixUnitaire}" type="number" minFractionDigits="2" maxFractionDigits="2"/> DH</td>
                            <td><fmt:formatNumber value="${v.total}" type="number" minFractionDigits="2" maxFractionDigits="2"/> DH</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</body>
</html>
