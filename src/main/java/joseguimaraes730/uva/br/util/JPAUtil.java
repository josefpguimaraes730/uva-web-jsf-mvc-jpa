package joseguimaraes730.uva.br.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    private static EntityManagerFactory factory;

    public static void openFactory() {
        if (factory == null) {
            factory = Persistence.createEntityManagerFactory("GeradorNA");
        }
    }

    public static EntityManager getEntityManager() {
        if (factory == null) {
            openFactory();
        }
        return factory.createEntityManager();
    }

    public static void closeFactory() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }

    public static void closeEntityManager() {
        closeFactory();
    }
}
