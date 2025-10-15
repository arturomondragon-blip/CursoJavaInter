package herencia;

import herencia.interfaces.*;

public class Pato implements Nadador, Volador {
	
    public void volar() {
        System.out.println("El pato está volando.");
    }
    
    public void nadar() {
        System.out.println("El pato está nadando.");
    }

    public void graznar() {
        System.out.println("El pato hace: ¡cuac cuac!");
    }
    
    public static void main(String[] args) {
        Pato miPato = new Pato();
        miPato.volar();
        miPato.nadar();
        miPato.graznar();
    }

}
