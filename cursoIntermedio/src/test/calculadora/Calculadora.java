package test.calculadora;

public class Calculadora {
	 // Método que suma dos enteros
    public int sumar(int a, int b) {
        return a + b;
    }

    // Sobrecarga del método: ahora suma tres enteros
    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Sobrecarga del método: ahora suma dos doubles
    public double sumar(double a, double b) {
        return a + b;
    }
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("Suma de 2 enteros: " + calc.sumar(5, 10));
        System.out.println("Suma de 3 enteros: " + calc.sumar(5, 10, 15));
        System.out.println("Suma de doubles: " + calc.sumar(5.5, 10.7));
    }
}
