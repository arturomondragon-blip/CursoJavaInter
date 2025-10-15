package herencia;

import herencia.interfaces.*;

public class Celular implements Llamada, Mensaje {
	public void enviarMensaje() {
		System.out.println("Enviando mensaje");
	}
	
	public void realizarLlamada() {
		System.out.println("Realizando llamada");
	}
	public static void main (String[] args) {
		Celular celular1 = new Celular();
		celular1.enviarMensaje();
		celular1.realizarLlamada();	
	}
}
