
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="gestionstocksamsung.model.Produit" %>

<%
    List<Produit> produits =
        (List<Produit>) request.getAttribute("produits");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion Stock Samsung</title>

    <style>
        body {
            font-family: Arial;
            background: #f4f6f9;
            margin: 30px;
        }

        h1 {
            color: #1428A0;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background: #1428A0;
            color: white;
        }

        a, button {
            padding: 8px 12px;
            text-decoration: none;
            border: none;
            cursor: pointer;
            border-radius: 4px;
        }

        .ajouter { background: #1428A0; color: white; }
        .modifier { background: #ffc107; color: black; }
        .supprimer { background: #dc3545; color: white; }
    </style>
</head>

<body>

<h1>Samsung – Gestion de Stock</h1>

<a class="ajouter"
   href="${pageContext.request.contextPath}/produits?action=nouveau">
   + Ajouter un produit
</a>

<br><br>

<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Description</th>
        <th>Prix</th>
        <th>Quantité</th>
        <th>Catégorie</th>
        <th>Actions</th>
    </tr>

    <% if (produits != null) {
        for (Produit p : produits) { %>

    <tr>
        <td><%= p.getIdProduit() %></td>
        <td><%= p.getNom() %></td>
        <td><%= p.getDescription() %></td>
        <td><%= p.getPrix() %> DH</td>
        <td><%= p.getQuantite() %></td>
        <td><%= p.getIdCategorie() %></td>

        <td>
            <a class="modifier"
               href="${pageContext.request.contextPath}/produits?action=modifier&id=<%= p.getIdProduit() %>">
               Modifier
            </a>

            <form method="post"
                  action="${pageContext.request.contextPath}/produits"
                  style="display:inline">

                <input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="idProduit"
                       value="<%= p.getIdProduit() %>">

                <button class="supprimer"
                        onclick="return confirm('Supprimer ce produit ?')">
                    Supprimer
                </button>
            </form>
        </td>
    </tr>

    <% } } %>

</table>

</body>
</html>
