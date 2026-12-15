package ad.dam_ad_ud3_practica2.dao;

import ad.dam_ad_ud3_practica2.modelo.Ciudad;
import ad.dam_ad_ud3_practica2.modelo.Pueblo;
import ad.dam_ad_ud3_practica2.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class GeografiaDAO {

    private boolean guardar(Object entidad) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(entidad);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    public boolean insertarCiudad(Ciudad ciudad) {
        return guardar(ciudad);
    }

    public boolean insertarPueblo(Pueblo pueblo) {
        return guardar(pueblo);
    }

    public Ciudad buscarCiudadPorNombre(String nombre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Ciudad c WHERE c.nombre = :nombre", Ciudad.class)
                    .setParameter("nombre", nombre)
                    .uniqueResult();
        }
    }

    public List<Ciudad> listarCiudades() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Ciudad", Ciudad.class).list();
        }
    }

    public List<Pueblo> listarPueblosPorCiudad(String nombreCiudad) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Pueblo p WHERE p.ciudad.nombre = :nombre", Pueblo.class)
                    .setParameter("nombre", nombreCiudad)
                    .list();
        }
    }
}
