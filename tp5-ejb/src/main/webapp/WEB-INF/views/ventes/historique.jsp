<%@ page contentType="text/html; charset=UTF-8" import="java.util.List,ma.eniad.app.model.Vente" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sales history</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Sales history</h1>
    <a href="<%= request.getContextPath() %>/produits">Back to products</a> |
    <a href="<%= request.getContextPath() %>/panier">Cart</a> |
    <a href="<%= request.getContextPath() %>/dashboard">Dashboard</a>

    <%
        List<Vente> ventes = (List<Vente>) request.getAttribute("ventes");
        if (ventes == null || ventes.isEmpty()) {
    %>
        <p>No sales yet.</p>
    <%
        } else {
    %>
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
                <%
                    for (Vente v : ventes) {
                %>
                <tr>
                    <td><%= v.getId() %></td>
                    <td><%= v.getDateVente() %></td>
                    <td><%= v.getProduitNom() %></td>
                    <td><%= v.getQuantite() %></td>
                    <td><%= String.format(java.util.Locale.US, "%.2f", v.getPrixUnitaire()) %> DH</td>
                    <td><%= String.format(java.util.Locale.US, "%.2f", v.getTotal()) %> DH</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    <%
        }
    %>
</body>
</html>
