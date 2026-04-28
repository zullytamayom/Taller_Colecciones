package colecciones;

import java.util.HashSet;

public class Biblioteca {
    private static HashSet<String> libros = new HashSet<>();

    public static void main(String[] args) {
        agregarLibro("El Quijote");
        agregarLibro("Cien años de soledad");
        agregarLibro("El Quijote");

        mostrarLibros();

        String busqueda = "Cien años de soledad";
        System.out.println("\n¿Está '" + busqueda + "'?: " + estaDisponible(busqueda));
        System.out.println("Total libros únicos: " + contarLibros());
    }

    public static void agregarLibro(String titulo) {
        if (libros.add(titulo)) {
            System.out.println("Libro guardado: " + titulo);
        } else {
            System.out.println("El libro '" + titulo + "' ya existe.");
        }
    }

    public static void mostrarLibros() {
        System.out.println("\n--- Catálogo de Libros ---");
        libros.forEach(System.out::println);
    }

    public static boolean estaDisponible(String titulo) {
        return libros.contains(titulo);
    }

    public static int contarLibros() {
        return libros.size();
    }
}
