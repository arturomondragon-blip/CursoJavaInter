package polimorfismo;

public class Main {

	public static void main(String[] args) {
		Vehiculo v1 = new Vehiculo();
		Vehiculo v2 = new Automovil();
		Vehiculo v3 = new Moto();
		v1.arrancar();
		v2.arrancar();
		v3.arrancar();
	}

}
