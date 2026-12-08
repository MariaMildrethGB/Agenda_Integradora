import java.util.Scanner;

public class utilidades {

    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } else {
                System.out.println("Entrada no válida. Escribe un número.");
                sc.nextLine();
            }
        }
    }

    public static String leerTextoObligatorio(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo no puede ir vacío. Intenta de nuevo.");
        }
    }
}