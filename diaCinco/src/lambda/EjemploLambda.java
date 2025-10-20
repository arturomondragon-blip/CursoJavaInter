package lambda;

import lambda.LambdaInterface.OperacionSuma;

public class EjemploLambda {
	 public static void main(String[] args) {
	        // Expresión lambda que suma dos números
	        OperacionSuma suma = (a, b) -> a + b;

	        int resultado = suma.operar(10, 7);
	        System.out.println("La suma es: " + resultado);
	    }

}



