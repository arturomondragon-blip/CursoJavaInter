
import java.util.logging.Logger;
import java.util.logging.Level;

public class EjemploLogBasico {
    private static final Logger logger = Logger.getLogger(EjemploLogBasico.class.getName());

    public static void main(String[] args) {
        logger.info("Inicio del programa");

        try {
            int resultado = dividir(10, 0);
            logger.warning("El resultado es: " + resultado);
        } catch (ArithmeticException e) {
            logger.log(Level.INFO, "Error al dividir: " + e.getMessage(), e);
        }

        logger.warning("Fin del programa");
    }

    public static int dividir(int a, int b) {
        logger.fine("Entrando al método dividir con valores: a=" + a + ", b=" + b);
        return a / b; // Genera ArithmeticException
    }

}
