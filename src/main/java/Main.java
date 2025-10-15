import java.util.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion; // Declaramos la variable dentro del metodo

        do {
            System.out.println("📊 === EJERCICIO 4 — MEJOR PERIODO DE UTILIDAD ===");
            System.out.println("Seleccione una opción:");
            System.out.println("1. Parte A — Subarreglo máximo (Kadane)");
            System.out.println("2. Parte B — Top 10 periodos no solapados");
            System.out.println("3. Parte C — Mediana y Percentiles (QuickSelect)");
            System.out.println("0. Salir");
            System.out.print("👉 Opción: ");

            opcion = scanner.nextInt(); // Leemos la opción

            switch (opcion) {
                case 1:
                    new ParteA().ejecutar();
                    break;
                case 2:
                    new ParteB().ejecutar();
                    break;
                case 3:
                    new ParteC().ejecutar();
                    break;
                case 0:
                    System.out.println("👋 Fin del programa.");
                    break;
                default:
                    System.out.println("Error: Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
