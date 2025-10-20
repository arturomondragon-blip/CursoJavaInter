package funcion;

import java.util.function.Predicate;

public class EjemploPredicate {
    public static void main(String[] args) {
        Predicate<String> esLargo = texto -> texto.length() > 5;

        System.out.println("¿'Hola buenas noches' es largo? " + esLargo.test("Hola buenas noches"));
        System.out.println("¿'dos' es largo? " + esLargo.test("dos"));
    }
}