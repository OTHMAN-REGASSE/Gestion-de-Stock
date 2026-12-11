
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="gestionstocksamsung.model.Utilisateur" %>

<%
    List<Utilisateur> utilisateurs =
        (List<Utilisateur>) request.getAttribute("utilisateurs");
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>Gestion des utilisateurs</title>

    <style>
        body {
            font-family: Arial, sans-serif;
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
            border: none;
            border-radius: 5px;
            text-decoration: none;
            cursor: pointer;
        }

        .ajouter {
            background: #1428A0;
            color: white;
        }

        .modifier {
            background: #ffc107;
            color: black;
        }

        .supprimer {
            background: #dc3545;
            color: white;
        }
    </style>
</head>

<body>

<h1>Gestion des utilisateurs Samsung</h1>

<a class="ajouter"
   href="${pageContext.request.contextPath}/utilisateurs?action=nouveau">
    + Ajouter un utilisateur
</a>

<br><br>

<table>

    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Email</th>
        <th>Téléphone</th>
        <th>Actions</th>
    </tr>

    <% if (utilisateurs != null) {
        for (Utilisateur u : utilisateurs) { %>

    <tr>

        <td><%= u.getIdUtilisateur() %></td>

        <td><%= u.getNom() %></td>

        <td><%= u.getEmail() %></td>

        <td><%= u.getTelephone() == null ? "" : u.getTelephone() %></td>

        <td>

            <a class="modifier"
               href="${pageContext.request.contextPath}/utilisateurs?action=modifier&id=<%= u.getIdUtilisateur() %>">
                Modifier
            </a>

            <form method="post"
                  action="${pageContext.request.contextPath}/utilisateurs"
                  style="display:inline"
                  onsubmit="return confirm('Voulez-vous supprimer cet utilisateur ?');">

                <input type="hidden" name="action" value="supprimer">

                <input type="hidden"
                       name="idUtilisateur"
                       value="<%= u.getIdUtilisateur() %>">

                <button type="submit" class="supprimer">
                    Supprimer
                </button>

            </form>

        </td>

    </tr>

    <% } } %>

    <% if (utilisateurs == null || utilisateurs.isEmpty()) { %>
        <tr>
            <td colspan="5">Aucun utilisateur trouvé.</td>
        </tr>
    <% } %>

</table>

<br>

<a href="${pageContext.request.contextPath}/dashboard">
    Retour au tableau de bord
</a>

</body>
</html>
