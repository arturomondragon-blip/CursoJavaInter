package enums;

public class EjemploEnumSimple {

	public static void main(String[] args) {
		DiaSemana dia = DiaSemana.MIÉRCOLES;

		switch (dia) {
		case LUNES:
			System.out.println("Inicio de la semana.");
			break;
		case VIERNES:
			System.out.println("Casi fin de semana.");
			break;
		case SABADO:
		case DOMINGO:
			System.out.println("¡Es fin de semana!");
			break;
		default:
			System.out.println("Día laboral normal.");
		}
	}

}
