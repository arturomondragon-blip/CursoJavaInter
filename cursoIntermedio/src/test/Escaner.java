package test;

import java.util.*;

public class Escaner {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Ingresa tu nombre: ");
		String nombre = scanner.nextLine(); // Lee una línea completa

		System.out.print("Ingresa tu edad: ");
		int edad = scanner.nextInt(); // Lee un número entero

		System.out.println("¡Hola, " + nombre + "! Tienes " + edad + " años.");
	}
}