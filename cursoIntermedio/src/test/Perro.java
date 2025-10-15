package test;

public class Perro extends Animal {
	
	public Perro(String nombre, int peso) {
        super(nombre, peso);
    }

    public void hacerLadrido() {
        System.out.println("El "+nombre + " que pesa "+ peso +" Kg "+" dice: Guau");
    }

    public void correr() {
        System.out.println("El "+nombre + " que pesa "+ peso +" Kg "+" está corriendo.");
    }

}
