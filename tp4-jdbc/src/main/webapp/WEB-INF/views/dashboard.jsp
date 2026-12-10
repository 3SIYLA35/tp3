<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Welcome <c:out value="${user}"/></h1>
    <ul>
        <li><a href="${ctx}/produits">Manage products</a></li>
        <li><a href="${ctx}/ventes">Sales history</a></li>
        <li><a href="${ctx}/logout">Logout</a></li>
    </ul>
</body>
</html>
