package ad.dam_ad_ud3_practica2.vista;

import ad.dam_ad_ud3_practica2.dao.GeografiaDAO;
import ad.dam_ad_ud3_practica2.modelo.Ciudad;
import ad.dam_ad_ud3_practica2.modelo.Pueblo;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class VistaConsola {

    private final Scanner sc = new Scanner(System.in);
    private final GeografiaDAO dao;

    public VistaConsola(GeografiaDAO dao) {
        this.dao = dao;
    }

    public void mostrarMenu() {
        String opcion;
        do {
            System.out.println("\n=== GESTION DE GEOGRAFIA ===");
            System.out.println("a) Insertar ciudad");
            System.out.println("b) Insertar pueblo en una ciudad");
            System.out.println("c) Consultar todas las ciudades");
            System.out.println("d) Consultar pueblos de una ciudad");
            System.out.println("s) Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextLine().trim().toLowerCase();

            switch (opcion) {
                case "a" ->
                    insertarCiudad();
                case "b" ->
                    insertarPueblo();
                case "c" ->
                    consultarCiudades();
                case "d" ->
                    consultarPueblos();
                case "s" ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion no valida.");
            }
        } while (!opcion.equals("s"));
    }

    private void insertarCiudad() {
        String nombre = leerTexto("Nombre: ");
        String provincia = leerTexto("Provincia: ");
        String cp = leerTexto("Codigo postal (5 caracteres): ");
        int habitantes = leerEntero("Habitantes: ", false);
        boolean capital = leerTexto("Es capital? (s/n): ").equalsIgnoreCase("s");

        if (dao.insertarCiudad(new Ciudad(nombre, provincia, cp, habitantes, capital))) {
            System.out.println("Ciudad guardada.");
        }
    }

    private void insertarPueblo() {
        String nombreCiudad = leerTexto("Nombre de la ciudad: ");
        Ciudad ciudad = dao.buscarCiudadPorNombre(nombreCiudad);
        if (ciudad == null) {
            System.out.println("No existe la ciudad '" + nombreCiudad + "'.");
            return;
        }

        String nombre = leerTexto("Nombre del pueblo: ");
        Integer habitantes = leerEntero("Habitantes: ", true);
        Integer altitud = leerEntero("Altitud: ", true);
        LocalDate fecha = leerFecha("Fecha fundacion yyyy-MM-dd: ");

        if (dao.insertarPueblo(new Pueblo(nombre, habitantes, altitud, fecha, ciudad))) {
            System.out.println("Pueblo guardado.");
        }
    }

    private void consultarCiudades() {
        List<Ciudad> ciudades = dao.listarCiudades();
        if (ciudades.isEmpty()) {
            System.out.println("No hay ciudades.");
        } else {
            for (Ciudad ciudade : ciudades) {
                System.out.println(ciudade);
            }
        }
    }

    private void consultarPueblos() {
        String nombreCiudad = leerTexto("Nombre de la ciudad: ");
        if (dao.buscarCiudadPorNombre(nombreCiudad) == null) {
            System.out.println("No existe la ciudad '" + nombreCiudad + "'.");
            return;
        }
        List<Pueblo> pueblos = dao.listarPueblosPorCiudad(nombreCiudad);
        if (pueblos.isEmpty()) {
            System.out.println("La ciudad no tiene pueblos.");
        } else {
            for (Pueblo pueblo : pueblos) {
                System.out.println(pueblo);
            }
        }
    }

    private String leerTexto(String msg) {
        while (true) {
            System.out.print(msg);
            String cadena = sc.nextLine().trim();
            if (!cadena.isEmpty()) {
                return cadena;
            }
            System.out.println("Campo obligatorio.");
        }
    }

    private Integer leerEntero(String msg, boolean opcional) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (opcional && s.isEmpty()) {
                return null;
            }
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Numero no valido.");
            }
        }
    }

    private LocalDate leerFecha(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (s.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(s);
            } catch (Exception e) {
                System.out.println("Formato invalido usa yyyy-MM-dd");
            }
        }
    }
}
