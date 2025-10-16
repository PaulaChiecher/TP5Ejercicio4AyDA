import java.util.List;
import java.util.ArrayList;

public class ParteB {

    public void ejecutar() {

        // Tamaños a probar (mismos que en Parte A)
        int[] tamanios = {200_000, 400_000, 600_000, 800_000, 1_000_000};
        int k = 10;

        List<Long> tiempos = new ArrayList<Long>();
        List<Integer> totalUtilidades = new ArrayList<Integer>();

        System.out.println("\n🏆 Resultados Parte B — Top " + k + " periodos no solapados");
        System.out.println("============================================================\n");

        // 🔁 Ejecutamos para cada tamaño
        for (int n : tamanios) {

            // 1️⃣ Generar datos de utilidad
            int[] utilidades = DataGenerator.generateProfitArray(n, -400, 400);

            // 2️⃣ Calcular Top-k
            long inicio = System.currentTimeMillis();
            List<Kadane.Result> topK = TopKSubarrays.topK(utilidades, k);
            long fin = System.currentTimeMillis();

            long tiempo = fin - inicio;
            tiempos.add(tiempo);

            // 3️⃣ Mostrar detalle de los 10 periodos
            System.out.println("n = " + n + " — Resultados Top " + k + " periodos");
            System.out.println("------------------------------------------------------------");

            int total = 0;
            for (int i = 0; i < topK.size(); i++) {
                Kadane.Result r = topK.get(i);
                total += r.maxSum;
                System.out.printf("Periodo %2d → Inicio: %7d | Fin: %7d | Utilidad: %8d%n",
                        (i + 1), r.start, r.end, r.maxSum);
            }

            totalUtilidades.add(total);

            System.out.println("------------------------------------------------------------");
            System.out.println("Total utilidad combinada: " + total);
            System.out.println("Tiempo total: " + tiempo + " ms");
            System.out.println();
        }

        // 🧮 Mostrar resumen comparativo final
        System.out.println("📊 Comparación de tiempos (Top-k no solapados):");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < tamanios.length; i++) {
            System.out.printf("n = %-8d | Total utilidad: %8d | Tiempo: %4d ms%n",
                    tamanios[i], totalUtilidades.get(i), tiempos.get(i));
        }

        System.out.println("------------------------------------------------------------");
        System.out.println("✅ Prueba completada. El algoritmo crece aproximadamente en O(k·n).");
    }
}


