package hilos;

public class CuentaBancaria {
	private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    // Método sincronizado para evitar accesos simultáneos
    public synchronized void retirarDinero(String cliente, double monto) {
        System.out.println(cliente + " intenta retirar $" + monto);

        if (saldo >= monto) {
            System.out.println(cliente + " está realizando el retiro...");
            try {
                Thread.sleep(1000); // Simula tiempo de procesamiento
            } catch (InterruptedException e) {
                System.out.println(cliente + " fue interrumpido durante el retiro.");
            }
            saldo -= monto;
            System.out.println(cliente + " completó el retiro. Saldo restante: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes para " + cliente + ". Saldo disponible: $" + saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
