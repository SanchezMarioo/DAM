/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package liga.liga_hibernate;

import liga.liga_dao.ConsultasDAO;
import liga.liga_dao.EquipoDAO;
import liga.liga_hibernate.modelo.Equipo;
import liga.liga_hibernate.modelo.Jugador;
import liga.liga_hibernate.util.HibernateUtil;

/**
 *
 * @author mario.sanper.2
 */
public class PruebaTransacciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        EquipoDAO dao = new EquipoDAO();
        ConsultasDAO c = new ConsultasDAO();
// 1. Traspaso correcto: Pablo Ortega (id 4) al Burgos CF (id 2)
        dao.traspasar(4, 2);
// 2. Traspaso imposible: el jugador 99 no existe
        dao.traspasar(99, 2);
// 3. Un jugador sin nombre: falla y se deshace TODO (equipo incluido)
        Equipo numancia = new Equipo("CD Numancia", "Soria");
        numancia.addJugador(new Jugador("Luis Yagüe", "Portero", 1, 0));
        numancia.addJugador(new Jugador(null, "Defensa", 2, 0));
        dao.insertar(numancia);
        System.out.println("Equipos tras el rollback: " + c.contarEquipos());
        Equipo zamora = new Equipo("Zamora CF", "Zamora");
        zamora.addJugador(new Jugador("Rubén Toro", "Portero", 1, 0));
        dao.insertar(zamora);
        System.out.println("Equipos tras insertar: " + c.contarEquipos());
        dao.borrar(zamora.getId());
        System.out.println("Equipos tras borrar: " + c.contarEquipos());
        HibernateUtil.cerrar();
// (sigue en la diapositiva siguiente)
    }

}
