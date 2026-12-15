package ad.dam_ad_ud3_practica2.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;

@Entity
@Table(
    name = "pueblo",
    uniqueConstraints = @UniqueConstraint(columnNames = {"nombre", "ciudad_id"})
)
public class Pueblo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(nullable = true)
    private Integer habitantes;

    @Column(nullable = true)
    private Integer altitud;

    @Column(name = "fecha_fundacion", nullable = true)
    private LocalDate fechaFundacion;

    @ManyToOne
    @JoinColumn(name = "ciudad_id", nullable = false)
    private Ciudad ciudad;

    public Pueblo() {
    }

    public Pueblo(String nombre, Integer habitantes, Integer altitud, LocalDate fechaFundacion, Ciudad ciudad) {
        this.nombre = nombre;
        this.habitantes = habitantes;
        this.altitud = altitud;
        this.fechaFundacion = fechaFundacion;
        this.ciudad = ciudad;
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

    public Integer getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(Integer habitantes) {
        this.habitantes = habitantes;
    }

    public Integer getAltitud() {
        return altitud;
    }

    public void setAltitud(Integer altitud) {
        this.altitud = altitud;
    }

    public LocalDate getFechaFundacion() {
        return fechaFundacion;
    }

    public void setFechaFundacion(LocalDate fechaFundacion) {
        this.fechaFundacion = fechaFundacion;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Pueblo [id=" + id
                + ", nombre=" + nombre
                + ", habitantes=" + habitantes
                + ", altitud=" + altitud
                + ", fechaFundacion=" + fechaFundacion + "]";
    }
}
