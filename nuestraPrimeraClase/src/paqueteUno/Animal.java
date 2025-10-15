package paqueteUno;

public class Animal {
	protected String nombre;
	protected int peso;

	public Animal(String nombre, int peso) {
		this.nombre = nombre;
		this.peso = peso;
	}

	public void correr() {
		System.out.println("El " + nombre + " esta corriendo");
	}

	public void pesar() {
		System.out.println("El " + nombre + " pesa" + peso + " kilogramos");
	}
}
