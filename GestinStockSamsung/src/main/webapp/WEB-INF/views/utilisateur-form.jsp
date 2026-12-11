
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="gestionstocksamsung.model.Utilisateur" %>

<%
    Utilisateur u =
        (Utilisateur) request.getAttribute("utilisateur");

    boolean modification = (u != null);
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>Gestion des utilisateurs Samsung</title>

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
            max-width: 500px;
            margin: 30px auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #1428A0;
            margin-bottom: 25px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-top: 15px;
        }

        input {
            width: 100%;
            padding: 12px;
            margin-top: 8px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        button {
            width: 100%;
            padding: 13px;
            margin-top: 25px;
            background: #1428A0;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 15px;
        }

        button:hover {
            background: #0d1c75;
        }

        .retour {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #1428A0;
            text-decoration: none;
        }

        .info {
            color: #777;
            font-size: 12px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>
        <%= modification
            ? "Modifier un utilisateur"
            : "Ajouter un utilisateur" %>
    </h1>

    <form method="post"
          action="${pageContext.request.contextPath}/utilisateurs">

        <input type="hidden"
               name="action"
               value="<%= modification ? "modifier" : "ajouter" %>">

        <% if (modification) { %>

            <input type="hidden"
                   name="idUtilisateur"
                   value="<%= u.getIdUtilisateur() %>">

        <% } %>

        <label>Nom complet :</label>

        <input type="text"
               name="nom"
               placeholder="Entrez le nom"
               value="<%= modification ? u.getNom() : "" %>"
               required>

        <label>Email :</label>

        <input type="email"
               name="email"
               placeholder="exemple@gmail.com"
               value="<%= modification ? u.getEmail() : "" %>"
               required>

        <label>Téléphone :</label>

        <input type="tel"
               name="telephone"
               placeholder="0612345678"
               pattern="0[5-7][0-9]{8}"
               maxlength="10"
               value="<%= modification && u.getTelephone() != null
                           ? u.getTelephone() : "" %>"
               required>

        <label>Mot de passe :</label>

        <input type="password"
               name="motDePasse"
               placeholder="<%= modification
                   ? "Laisser vide pour conserver l'ancien"
                   : "Entrez un mot de passe" %>"
               <%= modification ? "" : "required" %>>

        <% if (modification) { %>
            <p class="info">
                Laissez vide si vous ne souhaitez pas changer
                le mot de passe.
            </p>
        <% } %>

        <button type="submit">
            <%= modification
                ? "Enregistrer les modifications"
                : "Ajouter l'utilisateur" %>
        </button>

    </form>

    <a class="retour"
       href="${pageContext.request.contextPath}/utilisateurs">
        Retour à la liste des utilisateurs
    </a>

</div>

</body>
</html>
