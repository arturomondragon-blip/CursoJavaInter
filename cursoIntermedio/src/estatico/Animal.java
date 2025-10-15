package estatico;

public class Animal {
	public static int contador = 0;

	public Animal() {
		contador++;
	}

	public static void main(String[] args) {
		Animal a1 = new Animal();
		Animal a2 = new Animal();
		System.out.println(Animal.contador); 

	}
}
