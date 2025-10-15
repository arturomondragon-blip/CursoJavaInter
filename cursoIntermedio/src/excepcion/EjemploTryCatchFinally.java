package excepcion;

public class EjemploTryCatchFinally {
	public static void main(String[] args) {
        try {
            int resultado = 10 / 0; // lanza ArithmeticException
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: División entre cero no permitida.");
        } finally {
            System.out.println("Este bloque siempre se ejecuta, ocurra o no el error.");
        }
    }
}
