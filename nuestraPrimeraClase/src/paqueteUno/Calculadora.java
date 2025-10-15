package paqueteUno;

public class Calculadora {
	
	public int sumar(int a, int b) {
		return a + b;
	}
	public int sumar (int a, int b, int c) {
		return a+b+c;
	}
	public double sumar (double a, double b) {
		return a + b;
	}

	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
		System.out.println("La suma es "+calc.sumar(15, 17, 20));
		System.out.println("La suma es:" + calc.sumar(5, 10));
		System.out.println("La suma es: "+calc.sumar(13.5, 100));
	}

}
