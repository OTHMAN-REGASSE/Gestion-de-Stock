
package gestionstocksamsung.controller;

import gestionstocksamsung.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String sqlProduits = "SELECT COUNT(*) FROM produit";
        String sqlCategories = "SELECT COUNT(*) FROM categorie";
        String sqlUtilisateurs = "SELECT COUNT(*) FROM utilisateur";
        String sqlStock = "SELECT COALESCE(SUM(quantite), 0) FROM produit";
        String sqlFaible = "SELECT COUNT(*) FROM produit WHERE quantite <= 10";

        try (Connection con = DBConnection.getConnection()) {

            request.setAttribute("totalProduits",
                getCount(con, sqlProduits));

            request.setAttribute("totalCategories",
                getCount(con, sqlCategories));

            request.setAttribute("totalUtilisateurs",
                getCount(con, sqlUtilisateurs));

            request.setAttribute("totalStock",
                getCount(con, sqlStock));

            request.setAttribute("stockFaible",
                getCount(con, sqlFaible));

            request.getRequestDispatcher(
                "/WEB-INF/views/dashboard.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Erreur Dashboard", e);
        }
    }

    private int getCount(Connection con, String sql)
            throws SQLException {

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }
}
