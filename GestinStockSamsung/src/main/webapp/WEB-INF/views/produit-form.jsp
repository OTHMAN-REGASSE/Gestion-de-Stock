
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="gestionstocksamsung.model.Produit" %>

<%
    Produit p = (Produit) request.getAttribute("produit");
    boolean modification = (p != null);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulaire Produit</title>
</head>

<body>

<h2><%= modification ? "Modifier un produit" : "Ajouter un produit" %></h2>

<form method="post"
      action="${pageContext.request.contextPath}/produits">

    <input type="hidden" name="action"
           value="<%= modification ? "modifier" : "ajouter" %>">

    <% if (modification) { %>
        <input type="hidden" name="idProduit"
               value="<%= p.getIdProduit() %>">
    <% } %>

    <label>Nom :</label><br>
    <input type="text" name="nom" required
           value="<%= modification ? p.getNom() : "" %>">
    <br><br>

    <label>Description :</label><br>
    <input type="text" name="description"
           value="<%= modification ? p.getDescription() : "" %>">
    <br><br>

    <label>Prix (DH) :</label><br>
    <input type="number" step="0.01" min="0" name="prix" required
           value="<%= modification ? p.getPrix() : "" %>">
    <br><br>

    <label>Quantité :</label><br>
    <input type="number" min="0" name="quantite" required
           value="<%= modification ? p.getQuantite() : "" %>">
    <br><br>

    <label>ID Catégorie :</label><br>
    <input type="number" min="1" name="idCategorie" required
           value="<%= modification ? p.getIdCategorie() : "" %>">
    <br><br>

    <button type="submit">
        Enregistrer
    </button>

    <a href="${pageContext.request.contextPath}/produits">
        Annuler
    </a>

</form>

</body>
</html>
