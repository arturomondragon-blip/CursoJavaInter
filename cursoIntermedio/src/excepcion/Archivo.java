package excepcion;
import java.io.FileWriter;
import java.io.IOException;

public class Archivo {

	public static void main(String[] args) {
		try {
			FileWriter escritor = new FileWriter("miarchivo.txt");
			escritor.write("Hola desde file");
			escritor.close();
			System.out.println("Archivo escrito correctamente.");
		} catch (IOException e) {
			System.out.println("Ocurrió un error al escribir el archivo.");
			e.printStackTrace();
		}
	}

}
