package hilos;

public class Cliente implements Runnable {
	private String nombre;
    private CuentaBancaria cuenta;

    public Cliente(String nombre, CuentaBancaria cuenta) {
        this.nombre = nombre;
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 2; i++) { // cada cliente intenta retirar 2 veces
            cuenta.retirarDinero(nombre, 50.0);
        }
    }
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(150.0);

        Thread cliente1 = new Thread(new Cliente("Arturo", cuenta));
        Thread cliente2 = new Thread(new Cliente("Edgar", cuenta));
        Thread cliente3 = new Thread(new Cliente("Luis", cuenta));

        cliente1.start();
        cliente2.start();
        cliente3.start();
    }
}
