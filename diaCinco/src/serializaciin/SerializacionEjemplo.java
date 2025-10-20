package serializaciin;
import java.io.*;
public class SerializacionEjemplo {
    public static void guardarJuego(Jugador jugador) {
        // Usamos ObjectOutputStream para escribir el objeto a un flujo de bytes
        try (FileOutputStream fileOut = new FileOutputStream("partida.ser");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(jugador); // Serialización: convierte el objeto a bytes y lo escribe
            System.out.println(" Objeto Jugador serializado y guardado en partida.ser");

        } catch (IOException i) {
            i.printStackTrace();
        }
    }
    public static Jugador cargarJuego() {
        Jugador jugador = null;
        // Usamos ObjectInputStream para leer el flujo de bytes y convertirlo de nuevo a objeto
        try (FileInputStream fileIn = new FileInputStream("partida.ser");
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            jugador = (Jugador) in.readObject(); // Deserialización: lee los bytes y reconstruye el objeto
            System.out.println(" Objeto Jugador deserializado y cargado.");

        } catch (IOException | ClassNotFoundException i) {
            i.printStackTrace();
        }
        return jugador;
    }
    public static void main(String[] args) {
        Jugador jOriginal = new Jugador("Vegetta777", 99, "claveSecreta");
        guardarJuego(jOriginal); // Serializa

        Jugador jCargado = cargarJuego(); // Deserializa
        System.out.println("Nombre: " + jCargado.nombre); // "Neo"
        System.out.println("Nivel: " + jCargado.nivel);   // 99
        // La contraseña es 'null' porque fue marcada como 'transient' y NO se serializó
        System.out.println("Contraseña: " + jCargado.contrasena); // null
    }
}