package lambdaBanco;

public class Interes {
	public static void main(String[] args) {

        OperacionBancaria operacionInteres = (nombreCliente, saldo, valor) -> {
            double nuevoSaldo = saldo + (saldo * valor / 100);
            return "Cliente: " + nombreCliente + " | Interés aplicado: " + valor + "% | Nuevo saldo: $" + nuevoSaldo;
        };

        OperacionBancaria operacionComision = (nombreCliente, saldo, valor) -> {
            double nuevoSaldo = saldo - valor;
            return "Cliente: " + nombreCliente + " | Comisión aplicada: $" + valor + " | Nuevo saldo: $" + nuevoSaldo;
        };
        String resultado1 = operacionInteres.operar("Fernando", 15000.0, 5.0);
        String resultado2 = operacionComision.operar("Fernando", 15750.0, 75.0);

        System.out.println(resultado1);
        System.out.println(resultado2);
    }
}
