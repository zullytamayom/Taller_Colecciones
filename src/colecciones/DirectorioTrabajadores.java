package colecciones;

import java.util.HashMap;
import java.util.Map;

public class DirectorioTrabajadores {
    private static HashMap<String, Double> nomina = new HashMap<>();

    public static void main(String[] args) {
        agregarTrabajador("Ana", 2500.0);
        agregarTrabajador("Pedro", 1800.0);
        agregarTrabajador("Lucía", 3000.0);

        mostrarDirectorio();
        actualizarSalario("Pedro", 2000.0);

        System.out.println("\nSalario promedio: $" + calcularPromedio());
    }

    public static void agregarTrabajador(String nombre, Double salario) {
        nomina.put(nombre, salario);
        System.out.println("Registrado: " + nombre + " con $" + salario);
    }

    public static void mostrarDirectorio() {
        System.out.println("\n--- Nómina Actual ---");
        for (Map.Entry<String, Double> entry : nomina.entrySet()) {
            System.out.println("Trabajador: " + entry.getKey() + " | Salario: $" + entry.getValue());
        }
    }

    public static void actualizarSalario(String nombre, Double nuevoSalario) {
        if (nomina.containsKey(nombre)) {
            nomina.put(nombre, nuevoSalario);
            System.out.println("\nSalario actualizado para " + nombre);
        }
    }

    public static double calcularPromedio() {
        if (nomina.isEmpty()) return 0.0;
        double suma = 0;
        for (Double s : nomina.values()) {
            suma += s;
        }
        return suma / nomina.size();
    }
}
