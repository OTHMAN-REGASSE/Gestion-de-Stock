<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion - GestionStockSamsung</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f4f8;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .login-container {
            background: white;
            padding: 35px;
            width: 350px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            color: #1428a0;
        }

        input {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            box-sizing: border-box;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #1428a0;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            margin-top: 15px;
        }

        button:hover {
            background: #0d1c75;
        }

        .erreur {
            color: red;
            text-align: center;
        }
    </style>
</head>

<body>

<div class="login-container">

    <h2>GestionStockSamsung</h2>
    <p style="text-align:center;">Connectez-vous à votre compte</p>

    <% if (request.getAttribute("erreur") != null) { %>
        <p class="erreur">
            <%= request.getAttribute("erreur") %>
        </p>
    <% } %>

    <form action="<%= request.getContextPath() %>/login"
          method="post">

        <label>Email :</label>
        <input type="email"
               name="email"
               placeholder="Entrez votre email"
               required>

        <label>Mot de passe :</label>
        <input type="password"
               name="motDePasse"
               placeholder="Entrez votre mot de passe"
               required>

        <button type="submit">Se connecter</button>

    </form>

</div>

</body>
</html>
