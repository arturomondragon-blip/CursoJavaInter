package paqueteUno;

public class ClaseConstructor {
	
	public String nombre;
	public void correr() {
		System.out.println("Estoy corriendo");
	}

	public ClaseConstructor(String nombre) {
		this.nombre = nombre;
		
	}

	public static void main(String[] args) {
		ClaseConstructor objetoUno = new ClaseConstructor("Cesar");
		System.out.println(objetoUno.nombre);
		objetoUno.correr();
	}

}
