
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Dashboard Samsung</title>

    <style>
        body {
            font-family: Arial;
            background: #f4f6f9;
            margin: 0;
        }

        header {
            background: #1428A0;
            color: white;
            padding: 22px;
        }

        .container {
            padding: 30px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 20px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 2px 8px #ddd;
        }

        .card h3 {
            color: #555;
        }

        .number {
            font-size: 32px;
            font-weight: bold;
            color: #1428A0;
        }

        nav a {
            display: inline-block;
            background: #1428A0;
            color: white;
            padding: 12px 18px;
            margin: 8px 8px 0 0;
            text-decoration: none;
            border-radius: 5px;
        }

        nav a:hover {
            opacity: 0.85;
        }

        .alert {
            color: #dc3545;
        }

        /* Bouton Déconnexion */
        nav a.logout {
            background: #dc3545;
        }
    </style>

</head>

<body>

<header>
    <h1>Samsung – Gestion de Stock</h1>
    <p>Tableau de bord général</p>
</header>

<div class="container">

    <h2>Vue générale</h2>

    <div class="cards">

        <div class="card">
            <h3>Total Produits</h3>
            <div class="number">
                ${totalProduits}
            </div>
        </div>

        <div class="card">
            <h3>Catégories</h3>
            <div class="number">
                ${totalCategories}
            </div>
        </div>

        <div class="card">
            <h3>Utilisateurs</h3>
            <div class="number">
                ${totalUtilisateurs}
            </div>
        </div>

        <div class="card">
            <h3>Stock total</h3>
            <div class="number">
                ${totalStock}
            </div>
        </div>

        <div class="card">
            <h3>Stock faible</h3>
            <div class="number alert">
                ${stockFaible}
            </div>
        </div>

    </div>

    <h2>Navigation</h2>

    <nav>

        <a href="${pageContext.request.contextPath}/produits">
            Produits
        </a>

        <a href="${pageContext.request.contextPath}/categories">
            Catégories
        </a>

        <a href="${pageContext.request.contextPath}/mouvements">
            Mouvements
        </a>

        <a href="${pageContext.request.contextPath}/utilisateurs">
            Utilisateurs
        </a>

        <!-- Bouton Déconnexion -->
        <a class="logout"
           href="${pageContext.request.contextPath}/logout">
            Déconnexion
        </a>

    </nav>

</div>

</body>
</html>
