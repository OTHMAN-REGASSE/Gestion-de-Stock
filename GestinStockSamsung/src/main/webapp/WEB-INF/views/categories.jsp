
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="gestionstocksamsung.model.Categorie" %>

<%
    List<Categorie> categories =
        (List<Categorie>) request.getAttribute("categories");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des catégories</title>
    <style>
        body { font-family: Arial; margin: 30px; background: #f4f6f9; }
        h1 { color: #1428A0; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 12px; border: 1px solid #ddd; }
        th { background: #1428A0; color: white; }
    </style>
</head>
<body>

<h1>Gestion des catégories Samsung</h1>

<h3>Ajouter une catégorie</h3>

<form method="post" action="${pageContext.request.contextPath}/categories">
    <input type="hidden" name="action" value="ajouter">

    <input type="text" name="nom" placeholder="Nom catégorie" required>
    <input type="text" name="description" placeholder="Description">

    <button type="submit">Ajouter</button>
</form>

<br>

<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Description</th>
        <th>Action</th>
    </tr>

    <% if (categories != null) {
        for (Categorie c : categories) { %>

    <tr>
        <td><%= c.getIdCategorie() %></td>
        <td><%= c.getNom() %></td>
        <td><%= c.getDescription() %></td>
        <td>
            <form method="post"
                  action="${pageContext.request.contextPath}/categories"
                  onsubmit="return confirm('Supprimer cette catégorie ?');">

                <input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="idCategorie"
                       value="<%= c.getIdCategorie() %>">

                <button type="submit">Supprimer</button>
            </form>
        </td>
    </tr>

    <% } } %>
</table>

<br>
<a href="${pageContext.request.contextPath}/produits">Retour aux produits</a>

</body>
</html>
