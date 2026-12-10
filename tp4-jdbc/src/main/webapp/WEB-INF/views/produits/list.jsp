<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Products</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Product list</h1>

    <c:if test="${not empty sessionScope.flash}">
        <div class="flash"><c:out value="${sessionScope.flash}"/></div>
        <c:remove var="flash" scope="session"/>
    </c:if>

    <form method="get" action="${ctx}/produits">
        <input type="text" name="q" placeholder="Search by name..." value="<c:out value='${q}'/>">
        <select name="tri">
            <option value="nom" ${tri == 'nom' || empty tri ? 'selected' : ''}>Sort: Name (A-Z)</option>
            <option value="prix" ${tri == 'prix' ? 'selected' : ''}>Price low to high</option>
            <option value="prix_desc" ${tri == 'prix_desc' ? 'selected' : ''}>Price high to low</option>
            <option value="stock" ${tri == 'stock' ? 'selected' : ''}>Stock low to high</option>
        </select>
        <button type="submit">Filter</button>
        <a href="${ctx}/produits">Reset</a>
    </form>

    <br>
    <a href="${ctx}/produits?action=new">Add product</a> |
    <a href="${ctx}/ventes">Sales history</a> |
    <a href="${ctx}/dashboard">Dashboard</a>

    <c:choose>
        <c:when test="${empty produits}">
            <p>No product found.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Description</th>
                        <th>Price</th>
                        <th>Stock</th>
                        <th>Actions</th>
                        <th>Sell</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${produits}">
                        <tr>
                            <td><c:out value="${p.id}"/></td>
                            <td><c:out value="${p.nom}"/></td>
                            <td><c:out value="${p.description}"/></td>
                            <td><fmt:formatNumber value="${p.prix}" type="number" minFractionDigits="2" maxFractionDigits="2"/> DH</td>
                            <td class="${p.stock == 0 ? 'rupture' : ''}"><c:out value="${p.stock}"/></td>
                            <td>
                                <a href="${ctx}/produits?action=edit&amp;id=${p.id}">Edit</a>
                                <form class="inline-form" method="post" action="${ctx}/produits?action=delete"
                                      onsubmit="return confirm('Delete this product?');">
                                    <input type="hidden" name="id" value="${p.id}">
                                    <button type="submit">Delete</button>
                                </form>
                            </td>
                            <td>
                                <form class="inline-form" method="post" action="${ctx}/ventes">
                                    <input type="hidden" name="produitId" value="${p.id}">
                                    <input type="number" name="quantite" min="1" value="1" style="width: 60px;" required>
                                    <button type="submit">Sell</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</body>
</html>
