/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package liga.liga_hibernate;

import liga.liga_hibernate.util.HibernateUtil;

/**
 *
 * @author mario.sanper.2
 */
public class Liga_hibernate {

    public static void main(String[] args) {
        HibernateUtil.getSessionFactory();
        System.out.println("Tablas creadas: revisa phpMyAdmin");
        HibernateUtil.cerrar();
    }
}
