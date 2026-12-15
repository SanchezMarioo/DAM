package ad.dam_ad_ud3_practica2;

import ad.dam_ad_ud3_practica2.dao.GeografiaDAO;
import ad.dam_ad_ud3_practica2.util.HibernateUtil;
import ad.dam_ad_ud3_practica2.vista.VistaConsola;

public class App {

    public static void main(String[] args) {
        try {
            GeografiaDAO controller = new GeografiaDAO();
            VistaConsola vista = new VistaConsola(controller);
            vista.mostrarMenu();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
