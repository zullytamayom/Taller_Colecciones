package colecciones;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        ArrayList<String> tareas = new ArrayList<>();
        HashSet<String> libros = new HashSet<>();
        HashMap<String, Double> nomina = new HashMap<>();

        int opcion = 0;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Tareas | 2. Libros | 3. Nómina | 0. Salir");
            System.out.print("Seleccione: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Nombre de la tarea a agregar: ");
                tareas.add(sc.nextLine());
                System.out.println("Lista actual: " + tareas);
                System.out.println("Total pendientes: " + tareas.size());

            } else if (opcion == 2) {
                System.out.print("Título del libro: ");
                String libro = sc.nextLine();
                if (!libros.add(libro)) {
                    System.out.println("Ese libro ya está en la biblioteca.");
                }
                System.out.println("Libros únicos: " + libros);

            } else if (opcion == 3) {
                System.out.print("Nombre del trabajador: ");
                String nombre = sc.nextLine();
                System.out.print("Salario: ");
                double sueldo = sc.nextDouble();
                nomina.put(nombre, sueldo);

                double promedio = nomina.values().stream().mapToDouble(s -> s).average().orElse(0.0);
                System.out.println("Trabajadores: " + nomina);
                System.out.println("Promedio actual: $" + promedio);
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado.");
        sc.close();
    }
}
