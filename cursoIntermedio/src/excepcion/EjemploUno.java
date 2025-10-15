package excepcion;

public class EjemploUno {
	public static void main(String[] args) {
		try {
			int resultado = 10 / 0; // División entre cero}
			System.out.println("Resultado = " + resultado);
		} catch (ArithmeticException e) {
			System.err.println("Operación no válida");
		}finally {
			System.out.println("Porgrama termiando");
		}
	}
}
