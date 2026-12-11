
package gestionstocksamsung.controller;

import gestionstocksamsung.dao.ProduitDAO;
import gestionstocksamsung.model.Produit;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/produits")
public class ProduitServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProduitDAO produitDAO;

    @Override
    public void init() throws ServletException {
        produitDAO = new ProduitDAO();
    }

    // AFFICHER / CHERCHER / MODIFIER / NOUVEAU
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if (action == null || action.equals("liste")) {

                List<Produit> produits = produitDAO.findAll();

                request.setAttribute("produits", produits);

                request.getRequestDispatcher(
                    "/WEB-INF/views/produits.jsp"
                ).forward(request, response);

            }

            else if (action.equals("nouveau")) {

                request.getRequestDispatcher(
                    "/WEB-INF/views/produit-form.jsp"
                ).forward(request, response);

            }

            else if (action.equals("modifier")) {

                int id = Integer.parseInt(
                    request.getParameter("id")
                );

                Produit produit = produitDAO.findById(id);

                if (produit == null) {
                    response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Produit introuvable"
                    );
                    return;
                }

                request.setAttribute("produit", produit);

                request.getRequestDispatcher(
                    "/WEB-INF/views/produit-form.jsp"
                ).forward(request, response);

            }

            else if (action.equals("stockFaible")) {

                List<Produit> produits =
                    produitDAO.findStockFaible(10);

                request.setAttribute("produits", produits);

                request.getRequestDispatcher(
                    "/WEB-INF/views/produits.jsp"
                ).forward(request, response);

            }

            else if (action.equals("categorie")) {

                int idCategorie = Integer.parseInt(
                    request.getParameter("idCategorie")
                );

                List<Produit> produits =
                    produitDAO.findByCategorie(idCategorie);

                request.setAttribute("produits", produits);

                request.getRequestDispatcher(
                    "/WEB-INF/views/produits.jsp"
                ).forward(request, response);

            }

            else {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Action inconnue"
                );
            }

        } catch (SQLException | NumberFormatException e) {
            throw new ServletException(
                "Erreur lors de la gestion des produits", e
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

                Produit p = new Produit(
                    request.getParameter("nom"),
                    request.getParameter("description"),
                    Double.parseDouble(request.getParameter("prix")),
                    Integer.parseInt(request.getParameter("quantite")),
                    Integer.parseInt(request.getParameter("idCategorie"))
                );

                produitDAO.insert(p);

            }

            else if ("modifier".equals(action)) {

                Produit p = new Produit(
                    Integer.parseInt(request.getParameter("idProduit")),
                    request.getParameter("nom"),
                    request.getParameter("description"),
                    Double.parseDouble(request.getParameter("prix")),
                    Integer.parseInt(request.getParameter("quantite")),
                    Integer.parseInt(request.getParameter("idCategorie"))
                );

                produitDAO.update(p);

            }

            else if ("supprimer".equals(action)) {

                int id = Integer.parseInt(
                    request.getParameter("idProduit")
                );

                produitDAO.delete(id);

            }

            else {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Action inconnue"
                );
                return;
            }

            // Retourner à la liste après l'opération
            response.sendRedirect(
                request.getContextPath() + "/produits"
            );

        } catch (SQLException | NumberFormatException e) {
            throw new ServletException(
                "Erreur lors de l'enregistrement du produit", e
            );
        }
    }
}

