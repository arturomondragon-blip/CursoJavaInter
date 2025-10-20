package serializaciin;
import java.io.Serializable;
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;
    String nombre;
    transient int nivel;
    public transient String contrasena; 

    public Jugador(String nombre, int nivel, String contrasena) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.contrasena = contrasena;
    }
    public String getNombre() {
        return nombre;
    }
    public int getNivel() {
        return nivel;
    }

    public String getContrasena() {
        return contrasena;
    }

    @Override
    public String toString() {
        return "Jugador{" +
               "nombre='" + nombre + '\'' +
               ", nivel=" + nivel +
               ", contrasena='" + (contrasena != null ? "[Cifrada/Presente]" : "[No Serializada/Null]") + '\'' +
               '}';
    }
}