package main;

import pacienteDTO.PacienteDTO;
import pacienteDAO.PacienteDAO;
import pacienteDAOImpl.PacienteDAOImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PacienteDAO pacienteDAO = new PacienteDAOImpl();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== GESTIÓN DE PACIENTES ===");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("3. Actualizar paciente");
            System.out.println("4. Eliminar paciente");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    agregarPaciente(scanner, pacienteDAO);
                    break;
                case 2:
                    mostrarPacientes(pacienteDAO);
                    break;
                case 3:
                    actualizarPaciente(scanner, pacienteDAO);
                    break;
                case 4:
                    eliminarPaciente(scanner, pacienteDAO);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);

        scanner.close();
    }

    private static void agregarPaciente(Scanner scanner, PacienteDAO dao) {
        System.out.println("=== Agregar nuevo paciente ===");
        PacienteDTO p = new PacienteDTO();

        System.out.print("Nombre: ");
        p.setNombre(scanner.nextLine());

        System.out.print("Apellido paterno: ");
        p.setApellido_paterno(scanner.nextLine());

        System.out.print("Apellido materno: ");
        p.setApellido_materno(scanner.nextLine());

        System.out.print("Correo: ");
        p.setCorreo(scanner.nextLine());

        dao.agregarPaciente(p);
    }

    private static void mostrarPacientes(PacienteDAO dao) {
        System.out.println("=== Lista de pacientes ===");
        List<PacienteDTO> lista = dao.obtenerPacientes();
        if (lista.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
        } else {
            for (PacienteDTO p : lista) {
                System.out.println(p.getId_paciente() + " - " + p.getNombre() + " " + p.getApellido_paterno()
                        + " " + p.getApellido_materno() + " - " + p.getCorreo());
            }
        }
    }

    private static void actualizarPaciente(Scanner scanner, PacienteDAO dao) {
        System.out.println("=== Actualizar paciente ===");
        mostrarPacientes(dao);

        System.out.print("Ingrese el ID del paciente a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        PacienteDTO p = new PacienteDTO();
        p.setId_paciente(id);

        System.out.print("Nuevo nombre: ");
        p.setNombre(scanner.nextLine());

        System.out.print("Nuevo apellido paterno: ");
        p.setApellido_paterno(scanner.nextLine());

        System.out.print("Nuevo apellido materno: ");
        p.setApellido_materno(scanner.nextLine());

        System.out.print("Nuevo correo: ");
        p.setCorreo(scanner.nextLine());

        dao.actualizarPaciente(p);
    }

    private static void eliminarPaciente(Scanner scanner, PacienteDAO dao) {
        System.out.println("=== Eliminar paciente ===");
        mostrarPacientes(dao);

        System.out.print("Ingrese el ID del paciente a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        dao.eliminarPaciente(id);
    }
}
