package clases;

public class Main {

	public static void main(String[] args) {
		Empleado emp = new Empleado("Laura", 28, "Java");

        // Acceso a través de getters (encapsulamiento)
        System.out.println("Nombre: " + emp.getNombre());
        System.out.println("Edad: " + emp.getEdad());
        System.out.println("Lenguaje: " + emp.getLenguaje());

        // Usar método de la interfaz
        emp.programar();

        // Cambiar valores con setters
        emp.setEdad(29);
        emp.setLenguaje("Python");

        emp.programar();
        System.out.println("Edad: " + emp.getEdad());
        emp.setNombre("Jonatan");
        emp.programar();
    }
}
