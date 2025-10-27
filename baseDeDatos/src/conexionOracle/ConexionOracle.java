package conexionOracle;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConexionOracle {

    // Parámetros de conexión para Oracle
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe"; 
    private static final String USUARIO = "system"; // o tu usuario
    private static final String CONTRASENA = "123456"; // tu contraseña

    // Método para establecer la conexión
    public static Connection conectar() {
        Connection conexion = null;

        try {
            // Cargar el driver JDBC de Oracle
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Crear la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión exitosa a la base de datos Oracle.");

        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver JDBC de Oracle.");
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
