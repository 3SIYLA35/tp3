package ma.eniad.app.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/dashboard", "/produits", "/produits/*", "/ventes", "/ventes/*", "/panier", "/panier/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        boolean connected = (session != null && session.getAttribute("user") != null);

        if (!connected) {
            String target = req.getRequestURI();
            String query = req.getQueryString();
            if (query != null && !query.isBlank()) {
                target += "?" + query;
            }
            req.getSession(true).setAttribute("redirectAfterLogin", target);
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        chain.doFilter(request, response);
    }
}
