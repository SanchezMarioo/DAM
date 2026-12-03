package liga.liga_hibernate.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "jugador")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 60)
    private String nombre;
    @Column(length = 20)
    private String posicion;
    private Integer dorsal;
    private Integer goles;
// MUCHOS jugadores pertenecen a UN equipo
    @ManyToOne
    @JoinColumn(name = "equipo_id", nullable = false) // columna de la clave ajena
    private Equipo equipo;

    public Jugador(String nombre, String posicion, Integer dorsal, Integer goles, Equipo equipo) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.dorsal = dorsal;
        this.goles = goles;
        this.equipo = equipo;
    }

    public Jugador() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public Integer getDorsal() {
        return dorsal;
    }

    public void setDorsal(Integer dorsal) {
        this.dorsal = dorsal;
    }

    public Integer getGoles() {
        return goles;
    }

    public void setGoles(Integer goles) {
        this.goles = goles;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    @Override
    public String toString() {
        return "Jugador{id=" + id + ", nombre=" + nombre + ", posicion=" + posicion
                + ", dorsal=" + dorsal + ", goles=" + goles
                + ", equipo=" + (equipo != null ? equipo.getNombre() : null) + '}';

    }
}
