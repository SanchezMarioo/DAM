package ad.dam_ad_ud3_practica2.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory = crear(); // se crea UNA sola vez

    private static SessionFactory crear() {
        try {
            return new Configuration().configure().buildSessionFactory(); // lee hibernate.cfg.xml
        } catch (Throwable ex) {
            System.err.println("Error al crear la SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void cerrar() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }

    public static void shutdown() {
        cerrar();
    }
}
