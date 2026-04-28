import java.util.ArrayList;
import java.util.List;

public class ListaTareas {

    public static void main(String[] args) {
        List<String> tareas = new ArrayList<>();

        agregarTarea(tareas, "Estudiar Java");
        agregarTarea(tareas, "Hacer ejercicio");
        agregarTarea(tareas, "Comprar víveres");
        agregarTarea(tareas, "Leer un libro");

        mostrarTareas(tareas);

        marcarTareaCompletada(tareas, "Hacer ejercicio");
        marcarTareaCompletada(tareas, "Pasear al perro"); // Tarea que no existe

        mostrarTareas(tareas);

        System.out.println("\n📊 RESUMEN FINAL:");
        System.out.println("Total de tareas pendientes: " + tareas.size());
    }

    public static void agregarTarea(List<String> tareas, String tarea) {
        tareas.add(tarea);
        System.out.println("✓ Tarea agregada: " + tarea);
    }

    public static void mostrarTareas(List<String> tareas) {
        System.out.println("\n📋 LISTA DE TAREAS:");
        if (tareas.isEmpty()) {
            System.out.println("  (No hay tareas pendientes)");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + tareas.get(i));
            }
        }
    }

    public static void marcarTareaCompletada(List<String> tareas, String tarea) {
        if (tareas.remove(tarea)) {
            System.out.println("Tarea completada y eliminada: " + tarea);
        } else {
            System.out.println(" La tarea no existe: " + tarea);
        }
    }
}