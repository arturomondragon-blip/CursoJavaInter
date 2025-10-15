package test;

public class Felino extends Animal {
	public Felino(String nombre, int peso) {
		super(nombre, peso); // Llama al constructor de la clase padre
	}

	public void cazar() {
		System.out.println("El " + nombre + " que pesa "+ peso +" Kg "+" está cazando.");
	}
}
