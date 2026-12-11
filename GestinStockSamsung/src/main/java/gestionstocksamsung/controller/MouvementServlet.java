
package gestionstocksamsung.controller;

import gestionstocksamsung.dao.MouvementDAO;
import gestionstocksamsung.dao.ProduitDAO;
import gestionstocksamsung.model.Mouvement;
import gestionstocksamsung.model.Produit;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/mouvements")
public class MouvementServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MouvementDAO mouvementDAO;
    private ProduitDAO produitDAO;

    @Override
    public void init() {
        mouvementDAO = new MouvementDAO();
        produitDAO = new ProduitDAO();
    }

    // Afficher les mouvements
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        afficherPage(request, response);
    }

    // Ajouter une entrée ou une sortie
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String type = request.getParameter("type");
            String quantiteText = request.getParameter("quantite");
            String idProduitText = request.getParameter("idProduit");

            if (type == null || quantiteText == null
                    || idProduitText == null) {

                throw new IllegalArgumentException(
                    "Veuillez remplir tous les champs."
                );
            }

            type = type.trim();

            if (!"ENTREE".equals(type) && !"SORTIE".equals(type)) {
                throw new IllegalArgumentException(
                    "Type de mouvement invalide."
                );
            }

            int quantite = Integer.parseInt(quantiteText);
            int idProduit = Integer.parseInt(idProduitText);

            if (quantite <= 0 || idProduit <= 0) {
                throw new IllegalArgumentException(
                    "Veuillez saisir une quantité et un produit valides."
                );
            }

            HttpSession session = request.getSession(false);

            if (session == null
                    || session.getAttribute("idUtilisateur") == null) {

                response.sendRedirect(
                    request.getContextPath() + "/login"
                );
                return;
            }

            int idUtilisateur =
                (Integer) session.getAttribute("idUtilisateur");

            Mouvement mouvement = new Mouvement(
                type,
                quantite,
                idProduit,
                idUtilisateur
            );

            mouvementDAO.ajouter(mouvement);

            // Éviter le renvoi du formulaire après actualisation
            response.sendRedirect(
                request.getContextPath() + "/mouvements?success=1"
            );

            return;

        } catch (NumberFormatException e) {

            request.setAttribute(
                "erreur",
                "Veuillez saisir des nombres valides."
            );

        } catch (IllegalArgumentException | SQLException e) {

            request.setAttribute("erreur", e.getMessage());
        }

        afficherPage(request, response);
    }

    // Charger les données de la page
    private void afficherPage(HttpServletRequest request,
                              HttpServletResponse response)
                              throws ServletException, IOException {

        try {
            List<Mouvement> mouvements = mouvementDAO.findAll();
            List<Produit> produits = produitDAO.findAll();

            request.setAttribute("mouvements", mouvements);
            request.setAttribute("produits", produits);

            request.getRequestDispatcher(
                "/WEB-INF/views/mouvements.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                "Erreur lors du chargement des mouvements.", e
            );
        }
    }
}
