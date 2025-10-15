package paqueteUno;

public class ClaseUno {
	public String nombre = "Fernando";

	public void correr() {
		System.out.println("Estoy Corriendo");
	}

	public static void main(String[] args) {
		ClaseUno objeto = new ClaseUno();
		System.out.println(objeto.nombre);
		objeto.correr();

	}

}
