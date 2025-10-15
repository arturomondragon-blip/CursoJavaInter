package paqueteUno;

public class ClaseUno {
    public String nombre;
    
    public void correr() {
    	System.out.println("Estoy corriendo");
    }
    
    public ClaseUno(String nombre) {
    	this.nombre = nombre;
    }

    public static void main(String[] args) {
        ClaseUno obj = new ClaseUno("Artemio"); 
        System.out.println(obj.nombre); 
        obj.correr();
    }
}
