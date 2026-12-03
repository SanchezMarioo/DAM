/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package liga.liga_hibernate;

import java.util.ArrayList;
import java.util.List;
import liga.liga_dao.ConsultasDAO;
import liga.liga_dao.EquipoDAO;
import liga.liga_hibernate.modelo.Equipo;
import liga.liga_hibernate.modelo.Jugador;
import liga.liga_hibernate.util.HibernateUtil;

/**
 *
 * @author mario.sanper.2
 */
public class CargaDatos {

    public static void main(String[] args) {
        ConsultasDAO c = new ConsultasDAO();
        System.out.println("--- Equipos (" + c.contarEquipos() + ") ---");
        for (Equipo e : c.listarEquipos()) {
            System.out.println(" " + e);
        }
        System.out.println("--- Jugadores del Burgos CF ---");
        mostrar(c.jugadoresDeEquipo("Burgos CF"));
        System.out.println("--- Delanteros ---");
        mostrar(c.jugadoresPorPosicion("Delantero"));
        System.out.println("--- Los 3 máximos goleadores ---");
        mostrar(c.maximosGoleadores(3));
        System.out.println("--- Goles de la Cultural: " + c.golesDeEquipo("Cultural Leonesa"));
        System.out.println("--- Jugadores por equipo ---");
        for (Object[] fila : c.jugadoresPorEquipo()) {
            System.out.println(" " + fila[0] + ": " + fila[1]);
        }
        System.out.println("--- Jugadores de equipos de León ---");
        mostrar(c.jugadoresDeCiudad("León"));
        HibernateUtil.cerrar();
    }

    private static void mostrar(List<Jugador> lista) {
        for (Jugador j : lista) {
            System.out.println(" " + j.getDorsal() + " " + j.getNombre() + " ("
                    + j.getEquipo().getNombre() + ") " + j.getGoles() + " goles");
        }
    }
}
