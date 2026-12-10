<%@ page contentType="text/html; charset=UTF-8" import="java.util.Map,ma.eniad.app.model.Produit" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Product form</title>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
</head>
<body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
    <%
        Produit produit = (Produit) request.getAttribute("produit");
        if (produit == null) produit = new Produit();
        Map<String, String> erreurs = (Map<String, String>) request.getAttribute("erreurs");
        boolean isEdit = produit.getId() != null;
    %>
    <h1><%= isEdit ? "Edit product" : "New product" %></h1>

    <form method="post" action="<%= request.getContextPath() %>/produits">
        <% if (isEdit) { %>
            <input type="hidden" name="id" value="<%= produit.getId() %>">
        <% } %>

        <div>
            <label for="nom">Name *:</label><br>
            <input type="text" id="nom" name="nom" value="<%= produit.getNom() != null ? produit.getNom() : "" %>">
            <% if (erreurs != null && erreurs.get("nom") != null) { %>
                <div class="erreur"><%= erreurs.get("nom") %></div>
            <% } %>
        </div>
        <br>

        <div>
            <label for="description">Description:</label><br>
            <input type="text" id="description" name="description" value="<%= produit.getDescription() != null ? produit.getDescription() : "" %>">
            <% if (erreurs != null && erreurs.get("description") != null) { %>
                <div class="erreur"><%= erreurs.get("description") %></div>
            <% } %>
        </div>
        <br>

        <div>
            <label for="prix">Price *:</label><br>
            <input type="text" id="prix" name="prix" value="<%= produit.getPrix() != null ? produit.getPrix().toPlainString() : "" %>">
            <% if (erreurs != null && erreurs.get("prix") != null) { %>
                <div class="erreur"><%= erreurs.get("prix") %></div>
            <% } %>
        </div>
        <br>

        <div>
            <label for="stock">Stock:</label><br>
            <input type="number" id="stock" name="stock" value="<%= produit.getStock() %>">
            <% if (erreurs != null && erreurs.get("stock") != null) { %>
                <div class="erreur"><%= erreurs.get("stock") %></div>
            <% } %>
        </div>
        <br>

        <button type="submit">Save</button>
        <a href="<%= request.getContextPath() %>/produits">Cancel</a>
    </form>
</body>
</html>
