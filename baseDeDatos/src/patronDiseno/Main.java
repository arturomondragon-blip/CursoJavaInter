package patronDiseno;
import java.util.List;
import java.util.Scanner;
import baseDatos.PacienteDTO;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PacienteDAO dao = new PacienteDAO();
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== MENÚ PACIENTES =====");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("3. Actualizar paciente");
            System.out.println("4. Eliminar paciente");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    // CREATE
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido Paterno: ");
                    String apPaterno = sc.nextLine();
                    System.out.print("Apellido Materno: ");
                    String apMaterno = sc.nextLine();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine();
                    dao.agregarPaciente(new PacienteDTO(nombre, apPaterno, apMaterno, correo));
                    break;
                case 2:
                    // READ
                    List<PacienteDTO> pacientes = dao.obtenerPacientes();
                    System.out.println("\nLista de pacientes:");
                    if (pacientes.isEmpty()) {
                        System.out.println("No hay pacientes registrados.");
                    } else {
                        for (PacienteDTO p : pacientes) {
                            System.out.println(
                                p.getId_paciente() + " - " + p.getNombre() + " " + p.getApellido_paterno() +
                                " | " + p.getCorreo() + " | " + p.getFecha_registro()
                            );
                        }
                    }
                    break;
                case 3:
                    // UPDATE solo correo
                    System.out.print("Ingrese ID del paciente a actualizar: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine(); // limpiar buffer
                    
                    System.out.print("Nuevo correo: ");
                    String nuevoCorreo = sc.nextLine();
                    
                    dao.actualizarPaciente(idActualizar, nuevoCorreo);
                    break;
                case 4:
                    // DELETE
                    System.out.print("Ingrese ID del paciente a eliminar: ");
                    int idEliminar = sc.nextInt();
                    dao.eliminarPaciente(idEliminar);
                    break;
                case 5:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }
}
