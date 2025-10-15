package hilos;

public class HiloInterfaz implements Runnable {
	private String nombre;

	public HiloInterfaz(String nombre) {
	        this.nombre = nombre;
	    }

	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(nombre + " ejecutando paso " + i);
			try {
				Thread.sleep(1000); // Pausa 1 segundo
			} catch (InterruptedException e) {
				System.out.println(nombre + " fue interrumpido");
			}
		}
	}

	public static void main(String[] args) {
		Thread hilo1 = new Thread(new HiloInterfaz("Hilo 1"));
		Thread hilo2 = new Thread(new HiloInterfaz("Hilo 2"));
		hilo1.start();
		hilo2.start();
		System.out.println(hilo1.getName());
		System.out.println(hilo2.getName());
	}
}
