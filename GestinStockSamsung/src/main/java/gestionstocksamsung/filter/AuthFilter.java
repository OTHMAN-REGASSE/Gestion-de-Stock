package gestionstocksamsung.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
	    "/dashboard",
	    "/produits",
	    "/categories",
	    "/mouvements"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
                         throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        
        // Vérifier si l'utilisateur est connecté
        if (session != null && session.getAttribute("utilisateur") != null) {

            chain.doFilter(request, response);

        } else {

            // Redirection vers la page de connexion
            res.sendRedirect(req.getContextPath() + "/login");

        }
    }
}