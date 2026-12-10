<%@ page contentType="text/html; charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Database error</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Something went wrong</h1>
    <p>Database error or page not found.</p>
    <c:if test="${not empty requestScope['jakarta.servlet.error.message']}">
        <p class="erreur"><c:out value="${requestScope['jakarta.servlet.error.message']}"/></p>
    </c:if>
    <a href="${ctx}/produits">Back to products</a> |
    <a href="${ctx}/dashboard">Dashboard</a>
</body>
</html>
