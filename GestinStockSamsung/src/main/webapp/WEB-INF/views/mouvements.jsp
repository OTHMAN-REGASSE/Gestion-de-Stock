
<%@ page contentType="text/html;charset=UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="gestionstocksamsung.model.Mouvement" %>
<%@ page import="gestionstocksamsung.model.Produit" %>

<%
    List<Mouvement> mouvements =
        (List<Mouvement>) request.getAttribute("mouvements");

    List<Produit> produits =
        (List<Produit>) request.getAttribute("produits");

    SimpleDateFormat format =
        new SimpleDateFormat("dd/MM/yyyy HH:mm");

    String erreur = (String) request.getAttribute("erreur");
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>Gestion des mouvements Samsung</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 1200px;
            margin: auto;
        }

        h1, h2 {
            color: #1428A0;
        }

        .form-container {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 2px 8px #ddd;
            max-width: 550px;
            margin-bottom: 30px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-top: 15px;
        }

        input, select {
            width: 100%;
            padding: 12px;
            margin-top: 8px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 20px;
            background: #1428A0;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        button:hover {
            background: #0d1c75;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            margin-top: 20px;
        }

        th, td {
            padding: 13px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background: #1428A0;
            color: white;
        }

        .entree {
            color: #198754;
            font-weight: bold;
        }

        .sortie {
            color: #dc3545;
            font-weight: bold;
        }

        .erreur {
            color: #dc3545;
            background: #f8d7da;
            padding: 12px;
            border-radius: 5px;
        }

        .success {
            color: #198754;
            background: #d1e7dd;
            padding: 12px;
            border-radius: 5px;
        }

        .retour {
            display: inline-block;
            margin-top: 25px;
            color: #1428A0;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Gestion des mouvements de stock Samsung</h1>

    <% if (erreur != null) { %>
        <p class="erreur">
            <%= erreur %>
        </p>
    <% } %>

    <% if ("1".equals(request.getParameter("success"))) { %>
        <p class="success">
            Mouvement enregistré avec succès !
        </p>
    <% } %>

    <!-- FORMULAIRE MOUVEMENT -->

    <div class="form-container">

        <h2>Enregistrer un mouvement</h2>

        <form method="post"
              action="${pageContext.request.contextPath}/mouvements">

            <label>Type de mouvement :</label>

            <select name="type" required>

                <option value="">Choisir un type</option>

                <option value="ENTREE">
                    Entrée de stock
                </option>

                <option value="SORTIE">
                    Sortie de stock
                </option>

            </select>

            <label>Produit :</label>

            <select name="idProduit" required>

                <option value="">Choisir un produit</option>

                <% if (produits != null) {
                    for (Produit p : produits) { %>

                    <option value="<%= p.getIdProduit() %>">
                        <%= p.getNom() %>
                        (Stock : <%= p.getQuantite() %>)
                    </option>

                <% } } %>

            </select>

            <label>Quantité :</label>

            <input type="number"
                   name="quantite"
                   min="1"
                   placeholder="Entrez la quantité"
                   required>

            <button type="submit">
                Enregistrer le mouvement
            </button>

        </form>

    </div>

    <!-- HISTORIQUE -->

    <h2>Historique des mouvements</h2>

    <table>

        <thead>
            <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Produit</th>
                <th>Quantité</th>
                <th>Date</th>
                <th>Utilisateur</th>
            </tr>
        </thead>

        <tbody>

            <% if (mouvements != null && !mouvements.isEmpty()) {

                for (Mouvement m : mouvements) { %>

                <tr>

                    <td>
                        <%= m.getIdMouvement() %>
                    </td>

                    <td>
                        <% if ("ENTREE".equals(m.getType())) { %>
                            <span class="entree">ENTRÉE</span>
                        <% } else { %>
                            <span class="sortie">SORTIE</span>
                        <% } %>
                    </td>

                    <td>
                        <%= m.getNomProduit() %>
                    </td>

                    <td>
                        <%= m.getQuantite() %>
                    </td>

                    <td>
                        <%= m.getDateMouvement() != null
                            ? format.format(m.getDateMouvement())
                            : "" %>
                    </td>

                    <td>
                        <%= m.getNomUtilisateur() %>
                    </td>

                </tr>

            <% } } else { %>

                <tr>
                    <td colspan="6">
                        Aucun mouvement enregistré.
                    </td>
                </tr>

            <% } %>

        </tbody>

    </table>

    <a class="retour"
       href="${pageContext.request.contextPath}/dashboard">
        Retour au tableau de bord
    </a>

</div>

</body>
</html>
