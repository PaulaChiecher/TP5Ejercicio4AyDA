import java.util.ArrayList;
import java.util.List;

public class ParteA {

    /**
     * Ejecuta la Parte A del ejercicio 4:
     * Calcula el subarreglo máximo para varios tamaños (n) y mide tiempos.
     */
    public void ejecutar() {

        // Tamaños de prueba: 2e5, 4e5, 6e5, 8e5, 1e6
        int[] tamanios = {200_000, 400_000, 600_000, 800_000, 1_000_000};
        List<Long> tiempos = new ArrayList<Long>();

        System.out.println("\n📈 Resultados Parte A — Subarreglo máximo (Kadane)");
        System.out.println("--------------------------------------------------");

        for (int n : tamanios) {
            // 1️⃣ Generar datos aleatorios de utilidades entre -500 y 500
            int[] utilidades = DataGenerator.generateProfitArray(n, -500, 500);

            // 2️⃣ Medir tiempo de ejecución de Kadane
            long inicio = System.currentTimeMillis();
            Kadane.Result mejor = Kadane.maxSubarray(utilidades);
            long fin = System.currentTimeMillis();

            long tiempo = fin - inicio;
            tiempos.add(tiempo);

            // 3️⃣ Mostrar resultados resumidos
            System.out.printf("n = %-8d | Máx utilidad: %8d | Inicio: %7d | Fin: %7d | Tiempo: %4d ms%n",
                    n, mejor.maxSum, mejor.start, mejor.end, tiempo);
        }

        // 4️⃣ Mostrar resumen comparativo
        System.out.println("\n📊 Comparación de tiempos:");
        for (int i = 0; i < tamanios.length; i++) {
            System.out.printf("n = %-8d → %4d ms%n", tamanios[i], tiempos.get(i));
        }

        System.out.println("\n✅ Prueba completada. El crecimiento temporal es O(n), lineal en n.");
    }
}
