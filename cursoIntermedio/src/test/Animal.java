package test;

public class Animal {
	protected String nombre;
	protected int peso;

    public Animal(String nombre, int peso) {
        this.nombre = nombre;
        this.peso = peso;
    }

    public void tomarAgua() {
        System.out.println("El " + nombre + " toma agua.");
    }

    public void dormir() {
        System.out.println("El " + nombre + " está durmiendo.");
    }
}
