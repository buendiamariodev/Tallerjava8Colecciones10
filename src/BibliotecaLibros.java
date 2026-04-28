import java.util.HashSet;
import java.util.Set;

public class BibliotecaLibros {

    public static void main(String[] args) {
        Set<String> biblioteca = new HashSet<>();

        agregarLibro(biblioteca, "Cien años de soledad");
        agregarLibro(biblioteca, "El principito");
        agregarLibro(biblioteca, "Don Quijote de la Mancha");
        agregarLibro(biblioteca, "Cien años de soledad"); // Libro duplicado (no se agregará)
        agregarLibro(biblioteca, "Rayuela");

        mostrarLibros(biblioteca);

        verificarLibro(biblioteca, "El principito");
        verificarLibro(biblioteca, "Harry Potter");

        System.out.println("\n📊 RESUMEN :");
        System.out.println("Total de libros únicos en la biblioteca: " + contarLibros(biblioteca));
    }

    public static void agregarLibro(Set<String> libros, String libro) {
        if (libros.add(libro)) {
            System.out.println("✓ Libro agregado: " + libro);
        } else {
            System.out.println("⚠️ El libro '" + libro + "' ya existe (duplicado ignorado)");
        }
    }

    public static void mostrarLibros(Set<String> libros) {
        System.out.println("\n📚 BIBLIOTECA (Libros únicos):");
        if (libros.isEmpty()) {
            System.out.println("  (No hay libros en la biblioteca)");
        } else {
            int contador = 1;
            for (String libro : libros) {
                System.out.println("  " + contador + ". " + libro);
                contador++;
            }
        }
    }

    public static void verificarLibro(Set<String> libros, String libro) {
        System.out.println("\n🔍 Verificando libro: '" + libro + "'");
        if (libros.contains(libro)) {
            System.out.println("   El libro está DISPONIBLE");
        } else {
            System.out.println("   El libro NO está disponible");
        }
    }

    public static int contarLibros(Set<String> libros) {
        return libros.size();
    }
}