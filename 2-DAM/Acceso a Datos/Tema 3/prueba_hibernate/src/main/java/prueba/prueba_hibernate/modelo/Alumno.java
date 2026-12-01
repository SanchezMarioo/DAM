package prueba.prueba_hibernate.modelo;

import jakarta.persistence.*; // o los 6 imports uno a uno, siempre de jakarta

@Entity // esta clase es persistente
@Table(name = "alumno") // y se guarda en la tabla alumno
public class Alumno {

    @Id // clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT de MySQL
    private Integer id;
    @Column(nullable = false, length = 40)
    private String nombre;
    @Column(nullable = false, length = 60)
    private String apellidos;
    @Column(unique = true, length = 100)
    private String email;
    private Integer edad; // Integer y no int: la columna admite NULL

    public Alumno(String nombre, String apellidos, String email, Integer edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.edad = edad;
    }

    

    public Alumno() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Alumno{" + "id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", email=" + email + ", edad=" + edad + '}';
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }
    
}
