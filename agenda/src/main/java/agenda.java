import java.util.Scanner;

public class agenda {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        contactos gestorContactos = new contactos();
        citas gestorCitas = new citas();

        int opcion;

        do {
            System.out.println("\n===============================");
            System.out.println("   AGENDA DE CONTACTOS Y CITAS ");
            System.out.println("===============================");
            System.out.println("1. Registrar contacto");
            System.out.println("2. Registrar cita");
            System.out.println("3. Consultar citas y contactos");
            System.out.println("4. Buscar contacto");
            System.out.println("5. Mostrar todas las citas");
            System.out.println("6. Mostrar todos los contactos");
            System.out.println("7. Modificar cita o contacto");
            System.out.println("8. Eliminar cita o contacto");
            System.out.println("9. Salir");

            opcion = utilidades.leerEntero(sc, "Elige una opción: ");

            switch (opcion) {
                case 1 -> gestorContactos.registrar(sc);
                case 2 -> gestorCitas.registrar(sc);
                case 3 -> {
                    gestorContactos.mostrarTodos();
                    gestorCitas.mostrarTodas();
                }
                case 4 -> gestorContactos.buscar(sc);
                case 5 -> gestorCitas.mostrarTodas();
                case 6 -> gestorContactos.mostrarTodos();
                case 7 -> modificarElemento(sc, gestorContactos, gestorCitas);
                case 8 -> eliminarElemento(sc, gestorContactos, gestorCitas);
                case 9 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 9);

        sc.close();
    }

    private static void modificarElemento(Scanner sc, contactos gc, citas gcit) {
        System.out.println("\n1. Modificar contacto");
        System.out.println("2. Modificar cita");
        int tipo = utilidades.leerEntero(sc, "Elige qué modificar: ");

        if (tipo == 1) {
            gc.modificar(sc);
        } else if (tipo == 2) {
            gcit.modificar(sc);
        } else {
            System.out.println("Opción no válida.");
        }
    }

    private static void eliminarElemento(Scanner sc, contactos gc, citas gcit) {
        System.out.println("\n1. Eliminar contacto");
        System.out.println("2. Eliminar cita");
        int tipo = utilidades.leerEntero(sc, "Elige qué eliminar: ");

        if (tipo == 1) {
            gc.eliminar(sc);
        } else if (tipo == 2) {
            gcit.eliminar(sc);
        } else {
            System.out.println("Opción no válida.");
        }
    }
}