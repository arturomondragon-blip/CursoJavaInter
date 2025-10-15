package pruebaVehiculo;

public class PolimorfismoVehiculo {
	public static void main(String[] args) {
		Vehiculo v0 = new Vehiculo();
        Vehiculo v1 = new Automovil();     // Referencia de tipo Vehiculo
        Vehiculo v2 = new Moto();      // Referencia de tipo Vehiculo
        v0.arrancar();
        v1.arrancar(); // Llama al método de Coche
        v2.arrancar(); // Llama al método de Moto
    }
}
