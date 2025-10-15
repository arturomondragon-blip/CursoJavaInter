import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.*;

public class EjemploLog {
    private static final Logger logger = Logger.getLogger(EjemploLog.class.getName());

    public static void main(String[] args) {
        configurarLogger();
        try {
            int resultado = dividir(10, 5);
            logger.info("El resultado es: " + resultado);
        } catch (ArithmeticException e) {
            logger.log(Level.SEVERE, "Error al dividir: " + e.getMessage(), e);
        }

        logger.info("Fin del programa");
    }

    public static int dividir(int a, int b) {
        logger.fine("Entrando al método dividir con valores: a=" + a + ", b=" + b);
        return a / b; // Genera ArithmeticException
    }

    private static void configurarLogger() {
        logger.setUseParentHandlers(false); // Desactiva el log en consola

        try {
            // Crear carpeta "logs" si no existe
            java.io.File carpetaLogs = new java.io.File("logs");
            if (!carpetaLogs.exists()) {
                carpetaLogs.mkdirs();
            }

            // Crear nombre del archivo con fecha y hora
            String fechaHora = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String nombreArchivo = "logs/registro1_" + fechaHora + ".txt";

            // Crear FileHandler para escribir en el archivo
            FileHandler fileHandler = new FileHandler(nombreArchivo, true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

        } catch (IOException e) {
            System.err.println("Error al configurar el logger: " + e.getMessage());
        }
    }

}
