package paqueteUno;

public class Felino extends Animal {
	public Felino(String nombre, int peso) {
		super(nombre,peso);
	}
	public void cazar () {
		System.out.println("El "+ nombre + " esta cazando");
	}

	public static void main(String[] args) {
		Felino miFelino = new Felino("Leopardo", 70);
		miFelino.cazar();
		miFelino.correr();
		miFelino.pesar();
	}

}
