package funcion;
import java.util.function.Function;

public class EjemploFunction {
    public static void main(String[] args) {
        Function<String, Integer> longitud = texto -> texto.length();

        System.out.println("Longitud de 'Hola': " + longitud.apply("Hola"));
    }
}