
package gestionstocksamsung.controller;

import gestionstocksamsung.dao.UtilisateurDAO;
import gestionstocksamsung.model.Utilisateur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/utilisateurs")
public class UtilisateurServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() {
        utilisateurDAO = new UtilisateurDAO();
    }

    // AFFICHER / AJOUTER / MODIFIER
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if (action == null || action.equals("liste")) {

                request.setAttribute(
                    "utilisateurs",
                    utilisateurDAO.findAll()
                );

                request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateurs.jsp"
                ).forward(request, response);

            }

            else if (action.equals("nouveau")) {

                request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateur-form.jsp"
                ).forward(request, response);

            }

            else if (action.equals("modifier")) {

                int id = Integer.parseInt(
                    request.getParameter("id")
                );

                Utilisateur u = utilisateurDAO.findById(id);

                if (u == null) {
                    response.sendError(404, "Utilisateur introuvable");
                    return;
                }

                request.setAttribute("utilisateur", u);

                request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateur-form.jsp"
                ).forward(request, response);

            }

            else {
                response.sendError(400, "Action inconnue");
            }

        } catch (SQLException | NumberFormatException e) {

            throw new ServletException(
                "Erreur lors de la gestion des utilisateurs", e
            );
        }
    }

    // AJOUTER / MODIFIER / SUPPRIMER
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {

                String nom = request.getParameter("nom");
                String email = request.getParameter("email");
                String telephone = request.getParameter("telephone");
                String motDePasse = request.getParameter("motDePasse");

                if (nom == null || nom.trim().isEmpty()
                        || email == null || email.trim().isEmpty()
                        || motDePasse == null || motDePasse.isEmpty()) {

                    response.sendError(400, "Champs obligatoires manquants");
                    return;
                }

                Utilisateur u = new Utilisateur(
                    nom.trim(),
                    email.trim(),
                    telephone,
                    motDePasse
                );

                utilisateurDAO.insert(u);
            }

            else if ("modifier".equals(action)) {

                int id = Integer.parseInt(
                    request.getParameter("idUtilisateur")
                );

                String nom = request.getParameter("nom");
                String email = request.getParameter("email");
                String telephone = request.getParameter("telephone");
                String motDePasse = request.getParameter("motDePasse");

                if (nom == null || nom.trim().isEmpty()
                        || email == null || email.trim().isEmpty()) {

                    response.sendError(400, "Nom et email obligatoires");
                    return;
                }

                Utilisateur u = new Utilisateur(
                    id,
                    nom.trim(),
                    email.trim(),
                    telephone,
                    null
                );

                utilisateurDAO.update(u);

                // Modifier le mot de passe seulement
                // si un nouveau mot de passe est renseigné
                if (motDePasse != null && !motDePasse.isEmpty()) {
                    utilisateurDAO.updatePassword(id, motDePasse);
                }
            }

            else if ("supprimer".equals(action)) {

                int id = Integer.parseInt(
                    request.getParameter("idUtilisateur")
                );

                // Empêcher de supprimer son propre compte
                HttpSession session = request.getSession(false);

                if (session != null) {

                    Object idSession = session.getAttribute("idUtilisateur");

                    if (idSession != null
                            && Integer.parseInt(idSession.toString()) == id) {

                        response.sendError(
                            400,
                            "Vous ne pouvez pas supprimer votre propre compte."
                        );
                        return;
                    }
                }

                utilisateurDAO.delete(id);
            }

            else {
                response.sendError(400, "Action inconnue");
                return;
            }

            // Retour à la liste
            response.sendRedirect(
                request.getContextPath() + "/utilisateurs"
            );

        } catch (SQLException | NumberFormatException e) {

            throw new ServletException(
                "Erreur lors de l'enregistrement de l'utilisateur", e
            );
        }
    }
}
