package errorDriver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionError {

    // Parámetros de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/bdhospital?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "12345678";

    // Método para establecer la conexión
    public static Connection conectar() {
        Connection conexion = null;

        try {
            // Cargar correctamente el driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Crear la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión exitosa a la base de datos MySQL.");
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver JDBC de MySQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos.");
            e.printStackTrace();
        }

        return conexion;
    }

    // Método principal para probar la conexión
    public static void main(String[] args) {
        Connection conn = conectar();

        // Cerrar la conexión si fue exitosa
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
