package joseguimaraes730.uva.br.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import joseguimaraes730.uva.br.util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.*;
import java.io.IOException;

@WebFilter(servletNames = {"Faces Servlet"})
public class JPAFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        JPAUtil.openFactory();
        System.out.println("JPAFilter inicializado. EntityManagerFactory carregado.");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            chain.doFilter(request, response);
            transaction.commit();

        } catch (Exception e) {
            if (transaction.isActive()) {
                System.err.println("Exceção capturada. Realizando Rollback.");
                transaction.rollback();
            }
            throw new ServletException("Erro durante o processamento da transação JPA.", e);

        } finally {
            JPAUtil.closeEntityManager();
        }

    }

    @Override
    public void destroy() {
        JPAUtil.closeFactory();
        System.out.println("JPAFilter finalizado. EntityManagerFactory fechado.");

    }
}
