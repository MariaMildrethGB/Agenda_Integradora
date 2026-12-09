import java.util.Scanner;

public class contactos {

    private static final int MAX_CONTACTOS = 100;
    private static final int COLUMNAS = 5; // 0: nombre, 1: apellidos, 2: telefono, 3: correo, 4: direccion

    private String[][] matrizContactos = new String[MAX_CONTACTOS][COLUMNAS];
    private int totalContactos = 0;

    public void registrar(Scanner sc) {
        if (totalContactos >= MAX_CONTACTOS) {
            System.out.println("La agenda de contactos está llena.");
            return;
        }

        System.out.println("\n--- REGISTRAR CONTACTO ---");
        String nombre = utilidades.leerTextoObligatorio(sc, "Nombre: ");
        String apellidos = utilidades.leerTextoObligatorio(sc, "Apellidos: ");
        String telefono = utilidades.leerTelefonoValido(sc, "Teléfono: ");
        String correo = utilidades.leerTextoObligatorio(sc, "Correo: ");
        String direccion = utilidades.leerTextoObligatorio(sc, "Dirección: ");

        if (existeContactoDuplicado(nombre, apellidos, telefono, correo, -1)) {
            System.out.println("Ya existe un contacto registrado con ese mismo nombre/apellidos, teléfono o correo.");
            return;
        }

        matrizContactos[totalContactos][0] = nombre;
        matrizContactos[totalContactos][1] = apellidos;
        matrizContactos[totalContactos][2] = telefono;
        matrizContactos[totalContactos][3] = correo;
        matrizContactos[totalContactos][4] = direccion;

        totalContactos++;
        System.out.println("Contacto registrado correctamente.");
    }

    public void mostrarTodos() {
        System.out.println("\n--- TODOS LOS CONTACTOS ---");
        if (totalContactos == 0) {
            System.out.println("No hay contactos registrados.");
            return;
        }

        for (int fila = 0; fila < totalContactos; fila++) {
            imprimirFila(fila);
        }
    }

    public void buscar(Scanner sc) {
        System.out.println("\n--- BUSCAR CONTACTO ---");
        if (totalContactos == 0) {
            System.out.println("No hay contactos registrados.");
            return;
        }

        String termino = utilidades.leerTextoObligatorio(sc, "Nombre o apellido a buscar: ").toLowerCase();
        boolean encontrado = false;

        for (int fila = 0; fila < totalContactos; fila++) {
            String nombre = matrizContactos[fila][0].toLowerCase();
            String apellidos = matrizContactos[fila][1].toLowerCase();

            if (nombre.contains(termino) || apellidos.contains(termino)) {
                imprimirFila(fila);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron coincidencias.");
        }
    }

    public void modificar(Scanner sc) {
        mostrarTodos();
        if (totalContactos == 0) return;

        int fila = utilidades.leerEntero(sc, "Número de fila del contacto a modificar: ");
        if (fila < 0 || fila >= totalContactos) {
            System.out.println("Fila fuera de rango.");
            return;
        }

        String nuevoNombre = utilidades.leerTextoObligatorio(sc, "Nuevo nombre (" + matrizContactos[fila][0] + "): ");
        String nuevosApellidos = utilidades.leerTextoObligatorio(sc, "Nuevos apellidos (" + matrizContactos[fila][1] + "): ");
        String nuevoTelefono = utilidades.leerTelefonoValido(sc, "Nuevo teléfono (" + matrizContactos[fila][2] + "): ");
        String nuevoCorreo = utilidades.leerTextoObligatorio(sc, "Nuevo correo (" + matrizContactos[fila][3] + "): ");
        String nuevaDireccion = utilidades.leerTextoObligatorio(sc, "Nueva dirección (" + matrizContactos[fila][4] + "): ");

        if (existeContactoDuplicado(nuevoNombre, nuevosApellidos, nuevoTelefono, nuevoCorreo, fila)) {
            System.out.println("No se guardaron los cambios: ya existe otro contacto con esos datos.");
            return;
        }

        matrizContactos[fila][0] = nuevoNombre;
        matrizContactos[fila][1] = nuevosApellidos;
        matrizContactos[fila][2] = nuevoTelefono;
        matrizContactos[fila][3] = nuevoCorreo;
        matrizContactos[fila][4] = nuevaDireccion;

        System.out.println("Contacto actualizado.");
    }

    public void eliminar(Scanner sc) {
        mostrarTodos();
        if (totalContactos == 0) return;

        int fila = utilidades.leerEntero(sc, "Número de fila del contacto a eliminar: ");
        if (fila < 0 || fila >= totalContactos) {
            System.out.println("Fila fuera de rango.");
            return;
        }

        for (int i = fila; i < totalContactos - 1; i++) {
            for (int col = 0; col < COLUMNAS; col++) {
                matrizContactos[i][col] = matrizContactos[i + 1][col];
            }
        }

        for (int col = 0; col < COLUMNAS; col++) {
            matrizContactos[totalContactos - 1][col] = null;
        }

        totalContactos--;
        System.out.println("Contacto eliminado.");
    }




    private boolean existeContactoDuplicado(String nombre, String apellidos, String telefono, String correo, int filaIgnorada) {
        String nomLimpio = nombre.trim().toLowerCase();
        String apeLimpio = apellidos.trim().toLowerCase();
        String telLimpio = telefono.trim();
        String corLimpio = correo.trim().toLowerCase();

        for (int i = 0; i < totalContactos; i++) {
            if (i == filaIgnorada) continue;

            String nomExistente = matrizContactos[i][0].trim().toLowerCase();
            String apeExistente = matrizContactos[i][1].trim().toLowerCase();
            String telExistente = matrizContactos[i][2].trim();
            String corExistente = matrizContactos[i][3].trim().toLowerCase();

            boolean mismoNombreCompleto = nomExistente.equals(nomLimpio) && apeExistente.equals(apeLimpio);
            boolean mismoTelefono = !telLimpio.isEmpty() && telExistente.equals(telLimpio);
            boolean mismoCorreo = !corLimpio.isEmpty() && corExistente.equals(corLimpio);

            if (mismoNombreCompleto || mismoTelefono || mismoCorreo) {
                return true;
            }
        }
        return false;
    }


    private void imprimirFila(int fila) {
        System.out.println("Fila [" + fila + "] -> " +
                "Nombre: " + matrizContactos[fila][0] + " " + matrizContactos[fila][1] +
                " | Tel: " + matrizContactos[fila][2] +
                " | Correo: " + matrizContactos[fila][3] +
                " | Dirección: " + matrizContactos[fila][4]);
    }
}
