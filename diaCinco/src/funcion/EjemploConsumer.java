package funcion;

import java.util.function.Consumer;

public class EjemploConsumer {
    public static void main(String[] args) {
        Consumer<String> imprimir = texto -> System.out.println("Texto recibido: " + texto);

        imprimir.accept("¡Hola desde Consumer!");
    }
}

