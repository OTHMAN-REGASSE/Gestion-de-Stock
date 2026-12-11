package gestionstocksamsung.controller;

import gestionstocksamsung.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Afficher la page de connexion
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/views/login.jsp"
        ).forward(request, response);
    }

    // Vérifier les informations de connexion
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        if (email == null || motDePasse == null
                || email.trim().isEmpty()
                || motDePasse.isEmpty()) {

            request.setAttribute(
                "erreur", "Veuillez remplir tous les champs."
            );

            doGet(request, response);
            return;
        }

        String sql = "SELECT id_utilisateur, nom, email "
                   + "FROM utilisateur "
                   + "WHERE email = ? AND mot_de_passe = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ps.setString(2, motDePasse);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    // Créer une nouvelle session
                    HttpSession session = request.getSession(true);

                    // Enregistrer l'utilisateur connecté
                    session.setAttribute(
                        "utilisateur", rs.getString("email")
                    );

                    session.setAttribute(
                        "idUtilisateur",
                        rs.getInt("id_utilisateur")
                    );

                    session.setAttribute(
                        "nomUtilisateur", rs.getString("nom")
                    );

                    // Redirection vers les produits
                    response.sendRedirect(
                        request.getContextPath() + "/produits"
                    );

                } else {

                    request.setAttribute(
                        "erreur",
                        "Email ou mot de passe incorrect."
                    );

                    doGet(request, response);
                }
            }

        } catch (SQLException e) {

            throw new ServletException(
                "Erreur lors de la connexion", e
            );
        }
    }
}
