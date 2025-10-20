package funcion;

import java.util.function.Supplier;
import java.util.Random;

public class EjemploSupplier {
    public static void main(String[] args) {
        Supplier<Integer> numeroAleatorio = () -> new Random().nextInt(100);  // entre 0 y 99

        System.out.println("Número aleatorio: " + numeroAleatorio.get());
    }
}
