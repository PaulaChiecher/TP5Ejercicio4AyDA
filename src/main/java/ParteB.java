import java.util.*;

public class ParteB {

    public void ejecutar() {
        int n = 200_000;
        int[] utilidades = DataGenerator.generateProfitArray(n, -400, 400);
        int k = 10;

        long inicio = System.currentTimeMillis();
        List<Kadane.Result> topK = TopKSubarrays.topK(utilidades, k);
        long fin = System.currentTimeMillis();

        System.out.println("\n🏆 Resultados Parte B — Top " + k + " periodos");
        System.out.println("------------------------------------");
        for (int i = 0; i < topK.size(); i++) {
            Kadane.Result r = topK.get(i);
            System.out.printf("Periodo %2d → Inicio: %6d | Fin: %6d | Utilidad: %6d%n",
                    (i + 1), r.start, r.end, r.maxSum);
        }
        System.out.println("Tiempo total: " + (fin - inicio) + " ms");
    }
}
