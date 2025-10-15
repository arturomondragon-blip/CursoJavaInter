package hilos;

public class HiloBasico extends Thread {
	public void run() {
		System.out.println("Hola desde el hilo básico");
	}

	public static void main(String[] args) {
		HiloBasico hilo = new HiloBasico();
		hilo.start(); // Inicia el hilo
		System.out.println("Hola desde el hilo principal");

	}
}
