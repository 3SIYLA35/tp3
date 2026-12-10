<%@ page contentType="text/html; charset=UTF-8" import="java.util.List,java.math.BigDecimal,ma.eniad.app.model.LignePanier" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cart</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Shopping cart</h1>

    <%
        String flash = (String) session.getAttribute("flash");
        if (flash != null) {
            session.removeAttribute("flash");
    %>
        <div class="flash"><%= flash %></div>
    <%
        }
        List<LignePanier> lignes = (List<LignePanier>) request.getAttribute("lignes");
        BigDecimal total = (BigDecimal) request.getAttribute("total");
        if (total == null) total = BigDecimal.ZERO;
    %>

    <a href="<%= request.getContextPath() %>/produits">Back to products</a> |
    <a href="<%= request.getContextPath() %>/ventes">Sales history</a> |
    <a href="<%= request.getContextPath() %>/dashboard">Dashboard</a>

    <%
        if (lignes == null || lignes.isEmpty()) {
    %>
        <p>Cart is empty.</p>
    <%
        } else {
    %>
        <table>
            <thead>
                <tr>
                    <th>Product</th>
                    <th>Unit price</th>
                    <th>Qty</th>
                    <th>Subtotal</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (LignePanier lp : lignes) {
                %>
                <tr>
                    <td><%= lp.getProduit().getNom() %></td>
                    <td><%= String.format(java.util.Locale.US, "%.2f", lp.getProduit().getPrix()) %> DH</td>
                    <td><%= lp.getQuantite() %></td>
                    <td><%= String.format(java.util.Locale.US, "%.2f", lp.getSousTotal()) %> DH</td>
                    <td>
                        <form class="inline-form" method="post" action="<%= request.getContextPath() %>/panier">
                            <input type="hidden" name="action" value="retirer">
                            <input type="hidden" name="produitId" value="<%= lp.getProduit().getId() %>">
                            <button type="submit">Remove</button>
                        </form>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>

        <h3>Total: <%= String.format(java.util.Locale.US, "%.2f", total) %> DH</h3>

        <form method="post" action="<%= request.getContextPath() %>/panier">
            <input type="hidden" name="action" value="commander">
            <button type="submit">Checkout</button>
        </form>
    <%
        }
    %>
</body>
</html>
