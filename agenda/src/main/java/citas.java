import java.util.Scanner;

public class citas {

    private static final int MAX_CITAS = 100;
    private static final int COLUMNAS = 4; // 0: nombre, 1: dia, 2: hora, 3: descripcion

    private String[][] matrizCitas = new String[MAX_CITAS][COLUMNAS];
    private int totalCitas = 0;

    public void registrar(Scanner sc) {
        if (totalCitas >= MAX_CITAS) {
            System.out.println("La agenda de citas está llena.");
            return;
        }

        System.out.println("\n--- REGISTRAR CITA ---");
        String nombre = utilidades.leerTextoObligatorio(sc, "Nombre: ");
        String dia = utilidades.leerTextoObligatorio(sc, "Día: ");
        String hora = utilidades.leerTextoObligatorio(sc, "Hora: ");
        String descripcion = utilidades.leerTextoObligatorio(sc, "Descripción: ");

        if (existeCitaDuplicada(nombre, dia, hora, -1)) {
            System.out.println("Ya existe una cita empalmada en ese mismo día y hora (o con el mismo nombre en ese día).");
            return;
        }

        matrizCitas[totalCitas][0] = nombre;
        matrizCitas[totalCitas][1] = dia;
        matrizCitas[totalCitas][2] = hora;
        matrizCitas[totalCitas][3] = descripcion;

        totalCitas++;
        System.out.println("Cita registrada correctamente.");
    }

    public void mostrarTodas() {
        System.out.println("\n--- TODAS LAS CITAS ---");
        if (totalCitas == 0) {
            System.out.println("No hay citas registradas.");
            return;
        }

        for (int fila = 0; fila < totalCitas; fila++) {
            System.out.println("Fila [" + fila + "] -> " +
                    "Nombre: " + matrizCitas[fila][0] +
                    " | Día: " + matrizCitas[fila][1] +
                    " | Hora: " + matrizCitas[fila][2] +
                    " | Descripción: " + matrizCitas[fila][3]);
        }
    }

    public void modificar(Scanner sc) {
        mostrarTodas();
        if (totalCitas == 0) return;

        int fila = utilidades.leerEntero(sc, "Número de fila de la cita a modificar: ");
        if (fila < 0 || fila >= totalCitas) {
            System.out.println("Fila fuera de rango.");
            return;
        }

        String nuevoNombre = utilidades.leerTextoObligatorio(sc, "Nuevo nombre (" + matrizCitas[fila][0] + "): ");
        String nuevoDia = utilidades.leerTextoObligatorio(sc, "Nuevo día (" + matrizCitas[fila][1] + "): ");
        String nuevaHora = utilidades.leerTextoObligatorio(sc, "Nueva hora (" + matrizCitas[fila][2] + "): ");
        String nuevaDescripcion = utilidades.leerTextoObligatorio(sc, "Nueva descripción (" + matrizCitas[fila][3] + "): ");

        if (existeCitaDuplicada(nuevoNombre, nuevoDia, nuevaHora, fila)) {
            System.out.println("No se guardaron los cambios: ya existe otra cita en ese mismo día y hora.");
            return;
        }

        matrizCitas[fila][0] = nuevoNombre;
        matrizCitas[fila][1] = nuevoDia;
        matrizCitas[fila][2] = nuevaHora;
        matrizCitas[fila][3] = nuevaDescripcion;

        System.out.println("Cita actualizada.");
    }

    public void eliminar(Scanner sc) {
        mostrarTodas();
        if (totalCitas == 0) return;

        int fila = utilidades.leerEntero(sc, "Número de fila de la cita a eliminar: ");
        if (fila < 0 || fila >= totalCitas) {
            System.out.println("Fila fuera de rango.");
            return;
        }

        for (int i = fila; i < totalCitas - 1; i++) {
            for (int col = 0; col < COLUMNAS; col++) {
                matrizCitas[i][col] = matrizCitas[i + 1][col];
            }
        }

        for (int col = 0; col < COLUMNAS; col++) {
            matrizCitas[totalCitas - 1][col] = null;
        }

        totalCitas--;
        System.out.println("Cita eliminada.");
    }

    private boolean existeCitaDuplicada(String nombre, String dia, String hora, int filaIgnorada) {
        String nomLimpio = nombre.trim().toLowerCase();
        String diaLimpio = dia.trim().toLowerCase();
        String horaLimpia = hora.trim().toLowerCase();

        for (int i = 0; i < totalCitas; i++) {
            if (i == filaIgnorada) continue;

            String nomExistente = matrizCitas[i][0].trim().toLowerCase();
            String diaExistente = matrizCitas[i][1].trim().toLowerCase();
            String horaExistente = matrizCitas[i][2].trim().toLowerCase();

            boolean mismoDiaYHora = diaExistente.equals(diaLimpio) && horaExistente.equals(horaLimpia);
            boolean mismoNombreMismoDia = diaExistente.equals(diaLimpio) && nomExistente.equals(nomLimpio);

            if (mismoDiaYHora || mismoNombreMismoDia) {
                return true;
            }
        }
        return false;
    }
}