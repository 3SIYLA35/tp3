<%@ page contentType="text/html; charset=UTF-8" import="java.util.List,java.math.BigDecimal,ma.eniad.app.model.Produit" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Products</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <h1>Product list</h1>

    <%
        String flash = (String) session.getAttribute("flash");
        if (flash != null) {
            session.removeAttribute("flash");
    %>
        <div class="flash"><%= flash %></div>
    <%
        }
        String q = (String) request.getAttribute("q");
        String tri = (String) request.getAttribute("tri");
        if (q == null) q = "";
        if (tri == null) tri = "nom";
    %>

    <form method="get" action="<%= request.getContextPath() %>/produits">
        <input type="text" name="q" placeholder="Search by name..." value="<%= q %>">
        <select name="tri">
            <option value="nom" <%= "nom".equals(tri) ? "selected" : "" %>>Sort: Name (A-Z)</option>
            <option value="prix" <%= "prix".equals(tri) ? "selected" : "" %>>Price low to high</option>
            <option value="prix_desc" <%= "prix_desc".equals(tri) ? "selected" : "" %>>Price high to low</option>
            <option value="stock" <%= "stock".equals(tri) ? "selected" : "" %>>Stock low to high</option>
        </select>
        <button type="submit">Filter</button>
        <a href="<%= request.getContextPath() %>/produits">Reset</a>
    </form>

    <br>
    <a href="<%= request.getContextPath() %>/produits?action=new">Add product</a> |
    <a href="<%= request.getContextPath() %>/panier">Cart</a> |
    <a href="<%= request.getContextPath() %>/ventes">Sales history</a> |
    <a href="<%= request.getContextPath() %>/dashboard">Dashboard</a>

    <%
        List<Produit> produits = (List<Produit>) request.getAttribute("produits");
        if (produits == null || produits.isEmpty()) {
    %>
        <p>No product found.</p>
    <%
        } else {
    %>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Description</th>
                    <th>Price</th>
                    <th>Stock</th>
                    <th>Actions</th>
                    <th>Sell / Cart</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (Produit p : produits) {
                        BigDecimal prix = p.getPrix() != null ? p.getPrix() : BigDecimal.ZERO;
                        String stockCls = p.getStock() == 0 ? "rupture" : "";
                %>
                <tr>
                    <td><%= p.getId() %></td>
                    <td><%= p.getNom() %></td>
                    <td><%= p.getDescription() != null ? p.getDescription() : "" %></td>
                    <td><%= String.format(java.util.Locale.US, "%.2f", prix) %> DH</td>
                    <td class="<%= stockCls %>"><%= p.getStock() %></td>
                    <td>
                        <a href="<%= request.getContextPath() %>/produits?action=edit&id=<%= p.getId() %>">Edit</a>
                        <form class="inline-form" method="post" action="<%= request.getContextPath() %>/produits?action=delete"
                              onsubmit="return confirm('Delete this product?');">
                            <input type="hidden" name="id" value="<%= p.getId() %>">
                            <button type="submit">Delete</button>
                        </form>
                    </td>
                    <td>
                        <form class="inline-form" method="post" action="<%= request.getContextPath() %>/ventes">
                            <input type="hidden" name="produitId" value="<%= p.getId() %>">
                            <input type="number" name="quantite" min="1" value="1" style="width: 55px;" required>
                            <button type="submit">Sell</button>
                        </form>
                        <form class="inline-form" method="post" action="<%= request.getContextPath() %>/panier">
                            <input type="hidden" name="action" value="ajouter">
                            <input type="hidden" name="produitId" value="<%= p.getId() %>">
                            <input type="number" name="quantite" min="1" value="1" style="width: 55px;" required>
                            <button type="submit">Add to cart</button>
                        </form>
                    </td>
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
