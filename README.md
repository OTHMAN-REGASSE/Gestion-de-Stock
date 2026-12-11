# 📦 GestionStockSamsung

Application web de gestion de stock développée avec Java JEE dans le cadre d'un mini-projet académique.

## 🎯 Présentation

GestionStockSamsung permet de gérer les produits, les catégories, les utilisateurs et les mouvements de stock d'une entreprise.

## 🚀 Fonctionnalités

- Authentification des utilisateurs
- Tableau de bord avec statistiques
- Gestion des produits (CRUD)
- Gestion des catégories (CRUD)
- Gestion des utilisateurs (CRUD)
- Gestion des entrées et sorties de stock
- Mise à jour automatique des quantités
- Protection des pages avec AuthFilter

## 🛠️ Technologies utilisées

- Java JEE
- Jakarta Servlet
- JSP
- JDBC
- MySQL
- HTML / CSS
- Apache Tomcat 10

## 🏗️ Architecture

Le projet utilise le modèle MVC :

- Model : gestion des entités
- View : interfaces JSP
- Controller : Servlets
- DAO : accès à la base de données

## 🗄️ Base de données

Nom : `gestion_stock`

Le script SQL se trouve dans le dossier `database/`.

## ⚙️ Installation

1. Cloner le dépôt GitHub.
2. Importer le projet dans Eclipse.
3. Créer la base de données MySQL.
4. Exécuter le script SQL.
5. Configurer la connexion dans `DBConnection.java`.
6. Ajouter le projet à Apache Tomcat 10.
7. Lancer l'application.

## 👨‍💻 Auteur

Othman Regasse.
Mohamed Taha MAHJOUBI.
## 📸 Captures d'écran

### 1. Tableau de bord
![Dashboard](screenshots/dashboard.png)

### 2. Liste des produits
![Liste des produits](screenshots/produits.png)

### 3. Ajouter un produit
![Ajouter un produit](screenshots/ajouter-produit.png)
