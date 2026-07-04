import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 9) {
            System.out.println("\n=== AGENDA DE CONTACTOS ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Listar todos los contactos");
            System.out.println("5. Agregar grupo");
            System.out.println("6. Agregar contacto a grupo");
            System.out.println("7. Listar grupos");
            System.out.println("8. Mostrar contactos por grupo");
            System.out.println("9. Salir");
            System.out.println("==========================");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido del 1 al 9.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("--- AGREGAR CONTACTO ---");
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    agenda.agregarContacto(new Contacto(nombre, telefono, email));
                    break;

                case 2:
                    System.out.println("--- BUSCAR CONTACTO ---");
                    System.out.print("Nombre a buscar: ");
                    String nombreBuscar = scanner.nextLine();
                    Contacto encontrado = agenda.buscarContacto(nombreBuscar);
                    if (encontrado != null) {
                        System.out.println("Contacto encontrado: " + encontrado);
                    } else {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("--- ELIMINAR CONTACTO ---");
                    System.out.print("Nombre a eliminar: ");
                    String nombreEliminar = scanner.nextLine();
                    if (agenda.eliminarContacto(nombreEliminar)) {
                        System.out.println("Contacto eliminado correctamente.");
                    } else {
                        System.out.println("Error: El contacto no existía.");
                    }
                    break;

                case 4:
                    agenda.listarContactos();
                    break;

                case 5:
                    System.out.println("--- AGREGAR GRUPO ---");
                    System.out.print("Nombre del grupo: ");
                    String nombreGrupo = scanner.nextLine();
                    agenda.agregarGrupo(nombreGrupo);
                    break;

                case 6:
                    System.out.println("--- AGREGAR CONTACTO A GRUPO ---");
                    System.out.print("Nombre del contacto: ");
                    String cGrupo = scanner.nextLine();
                    System.out.print("Nombre del grupo: ");
                    String gGrupo = scanner.nextLine();
                    agenda.agregarContactoAGrupo(cGrupo, gGrupo);
                    break;

                case 7:
                    agenda.listarGrupos();
                    break;

                case 8:
                    System.out.println("--- CONTACTOS POR GRUPO ---");
                    System.out.print("Nombre del grupo: ");
                    String grpMostrar = scanner.nextLine();
                    agenda.mostrarContactosPorGrupo(grpMostrar);
                    break;

                case 9:
                    System.out.println("¡Saliendo del sistema! Gracias por usar la Agenda.");
                    break;

                default:
                    System.out.println("Opción inválida. Elige un número entre 1 y 9.");
            }
        }
        scanner.close();
    }
}