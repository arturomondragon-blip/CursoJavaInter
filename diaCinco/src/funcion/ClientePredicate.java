package funcion;
import java.util.*;
import java.util.function.Predicate;

public class ClientePredicate {
	String nombre;
	int edad;
	double ingresoMensual;
	boolean tieneDeudas;
	ClientePredicate(String nombre, int edad, double ingresoMensual, boolean tieneDeudas){
		this.nombre = nombre;
		this.edad = edad;
		this.ingresoMensual = ingresoMensual;
		this.tieneDeudas = tieneDeudas;
	}
	public static void main(String[] args) {
		List<ClientePredicate> clientes = Arrays.asList(new ClientePredicate("Ana",29,30000, false),
				new ClientePredicate("Ramiro",60,18900, true),
				new ClientePredicate("Pedro",40,18900, true),
				new ClientePredicate("Juan",40,18900, true));
		Predicate<ClientePredicate> ingresosAltos = c -> c.ingresoMensual >= 20000;
		Predicate<ClientePredicate> mayorEdad = c -> c.edad >= 18;
		Predicate<ClientePredicate> sinDeudas = c -> !c.tieneDeudas;
		Predicate<ClientePredicate> clienteAprobado= ingresosAltos.and(sinDeudas).and(mayorEdad);
		System.out.println("Evaluación de crédito");
		
		for(ClientePredicate c:clientes) {
			if(clienteAprobado.test(c)){
				System.out.println(c.nombre + " tiene crédito aprobado");
				
			}else {
				System.out.println(c.nombre + " no tiene crédito aprobado");
			}
		}
				
	}

}
