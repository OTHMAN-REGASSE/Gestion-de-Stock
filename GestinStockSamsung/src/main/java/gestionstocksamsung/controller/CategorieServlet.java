
package gestionstocksamsung.controller;

import gestionstocksamsung.dao.CategorieDAO;
import gestionstocksamsung.model.Categorie;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/categories")
public class CategorieServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private CategorieDAO categorieDAO;

    @Override
    public void init() {
        categorieDAO = new CategorieDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        try {
            request.setAttribute("categories", categorieDAO.findAll());

            request.getRequestDispatcher(
                "/WEB-INF/views/categories.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {

                Categorie c = new Categorie(
                    request.getParameter("nom"),
                    request.getParameter("description")
                );

                categorieDAO.insert(c);

            } else if ("modifier".equals(action)) {

                Categorie c = new Categorie(
                    Integer.parseInt(request.getParameter("idCategorie")),
                    request.getParameter("nom"),
                    request.getParameter("description")
                );

                categorieDAO.update(c);

            } else if ("supprimer".equals(action)) {

                int id = Integer.parseInt(
                    request.getParameter("idCategorie")
                );

                categorieDAO.delete(id);

            } else {
                response.sendError(400, "Action inconnue");
                return;
            }

            response.sendRedirect(
                request.getContextPath() + "/categories"
            );

        } catch (SQLException | NumberFormatException e) {
            throw new ServletException(
                "Erreur de gestion des catégories", e
            );
        }
    }
}
