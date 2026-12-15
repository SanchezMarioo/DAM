package ad.dam_ad_ud3_practica2.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ciudad")
public class Ciudad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, length = 30)
    private String provincia;

    @Column(name = "cod_postal", nullable = false, length = 5, columnDefinition = "CHAR(5)")
    private String codigoPostal;

    @Column(nullable = false)
    private int habitantes;

    @Column(nullable = false)
    private boolean capital;

    @OneToMany(mappedBy = "ciudad", cascade = CascadeType.ALL)
    private List<Pueblo> pueblos = new ArrayList<>();

    public Ciudad() {
    }

    public Ciudad(String nombre, String provincia, String codigoPostal, int habitantes, boolean capital) {
        this.nombre = nombre;
        this.provincia = provincia;
        this.codigoPostal = codigoPostal;
        this.habitantes = habitantes;
        this.capital = capital;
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

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public int getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(int habitantes) {
        this.habitantes = habitantes;
    }

    public boolean isCapital() {
        return capital;
    }

    public void setCapital(boolean capital) {
        this.capital = capital;
    }

    public List<Pueblo> getPueblos() {
        return pueblos;
    }

    public void setPueblos(List<Pueblo> pueblos) {
        this.pueblos = pueblos;
    }

    @Override
    public String toString() {
        return "Ciudad [id=" + id
                + ", nombre=" + nombre
                + ", provincia=" + provincia
                + ", codPostal=" + codigoPostal
                + ", habitantes=" + habitantes
                + ", capital=" + (capital ? "Si" : "No") + "]";
    }
}
