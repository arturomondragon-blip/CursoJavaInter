package interfaceFunciona;

public class Hola {
	public static void main(String[] args) {
        Saludo saludo = nombre -> System.out.println("Hola, " + nombre + "!");
        saludo.saludar("Carlos");
    }

}
