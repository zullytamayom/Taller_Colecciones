package colecciones;

import java.util.ArrayList;

public class GestionTareas {
    private static ArrayList<String> tareas = new ArrayList<>();

    public static void main(String[] args) {
        agregarTarea("Aprender Java 8");
        agregarTarea("Comprar café");
        agregarTarea("Configurar el IDE");

        mostrarTareas();
        marcarCompletada(1);

        System.out.println("Tareas pendientes: " + contarPendientes());
    }

    public static void agregarTarea(String tarea) {
        tareas.add(tarea);
        System.out.println("Agregada: " + tarea);
    }

    public static void mostrarTareas() {
        System.out.println("\n--- Lista de Tareas ---");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println(i + ". " + tareas.get(i));
        }
    }

    public static void marcarCompletada(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            System.out.println("\nCompletada y eliminada: " + tareas.remove(indice));
        }
    }

    public static int contarPendientes() {
        return tareas.size();
    }
}
