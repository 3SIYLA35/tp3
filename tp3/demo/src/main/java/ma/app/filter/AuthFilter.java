package ma.app.filter;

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

@WebFilter(urlPatterns={"/dashboard","/produits","/produits/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest) request;
        HttpServletResponse resp=(HttpServletResponse) response;
        HttpSession session=req.getSession(false);
        boolean isLoggedIn=(session!=null && session.getAttribute("user")!=null);
        if(isLoggedIn){
            chain.doFilter(request, response);
        }else{
            String requestUri=req.getRequestURI();
            String queryString=req.getQueryString();
            String redirectUrl=requestUri+(queryString!=null?"?"+queryString:"");
            HttpSession newSession=req.getSession(true);
            newSession.setAttribute("redirectUrl", redirectUrl);
            resp.sendRedirect(req.getContextPath()+"/login");
        }

    }
    
    
}
