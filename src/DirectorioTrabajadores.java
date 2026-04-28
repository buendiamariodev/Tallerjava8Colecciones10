
import java.util.HashMap;
import java.util.Map;

public class DirectorioTrabajadores {

    public static void main(String[] args) {
        Map<String, Double> trabajadores = new HashMap<>();

        agregarTrabajador(trabajadores, "Ana García", 2500.0);
        agregarTrabajador(trabajadores, "Luis Martínez", 3000.0);
        agregarTrabajador(trabajadores, "Marta Rodríguez", 2800.0);
        agregarTrabajador(trabajadores, "Carlos López", 3200.0);

        mostrarTrabajadores(trabajadores);

        actualizarSalario(trabajadores, "Luis Martínez", 3500.0);
        actualizarSalario(trabajadores, "Pedro Pérez", 4000.0); // Trabajador que no existe

        System.out.println("\n📋 DESPUÉS DE ACTUALIZAR SALARIOS:");
        mostrarTrabajadores(trabajadores);

        System.out.println("\n📊 RESUMEN:");
        System.out.printf("Salario promedio de todos los trabajadores: $%.2f\n",
                calcularSalarioPromedio(trabajadores));
        System.out.println("Total de trabajadores: " + trabajadores.size());
    }

    public static void agregarTrabajador(Map<String, Double> trabajadores, String nombre, double salario) {
        trabajadores.put(nombre, salario);
        System.out.println("✓ Trabajador agregado: " + nombre + " - Salario: $" + salario);
    }

    public static void mostrarTrabajadores(Map<String, Double> trabajadores) {
        System.out.println("\n🏢 DIRECTORIO DE TRABAJADORES:");
        if (trabajadores.isEmpty()) {
            System.out.println("  (No hay trabajadores registrados)");
        } else {
            int contador = 1;
            for (Map.Entry<String, Double> entry : trabajadores.entrySet()) {
                System.out.printf("  %d. %s : $%.2f%n",
                        contador, entry.getKey(), entry.getValue());
                contador++;
            }
        }
    }

    public static void actualizarSalario(Map<String, Double> trabajadores, String nombre, double nuevoSalario) {
        System.out.println("\n Actualizando salario de: " + nombre);
        if (trabajadores.containsKey(nombre)) {
            trabajadores.put(nombre, nuevoSalario);
            System.out.println("  ✓ Nuevo salario: $" + nuevoSalario);
        } else {
            System.out.println("   Error: El trabajador '" + nombre + "' no existe en el directorio");
        }
    }

    public static double calcularSalarioPromedio(Map<String, Double> trabajadores) {
        if (trabajadores.isEmpty()) {
            return 0.0;
        }

        double suma = 0.0;
        for (double salario : trabajadores.values()) {
            suma += salario;
        }
        return suma / trabajadores.size();
    }
}