package anotacion;

public class EjemploDosAnotacion {

	@Deprecated  
    public static void metodoAntiguo() {
        System.out.println("Método antiguo: está obsoleto.");
    }

    public static void metodoNuevo() {
        System.out.println("Método nuevo: úsame en lugar del antiguo.");
    }

    public static void main(String[] args) {
        
        metodoNuevo();
    }

}
