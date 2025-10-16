import java.util.Arrays;

public class ParteC {

    public void ejecutar() {
        int n = 500_000;
        int[] datos = DataGenerator.generateProfitArray(n, 0, 10_000_000);

        System.out.println("\n📊 Resultados Parte C — Mediana y Percentiles");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-25s %-12s %-15s %-10s %-10s%n",
                "Algoritmo", "Tiempo(ms)", "Comparaciones", "Swaps", "Mem(KB)");
        System.out.println("------------------------------------------------------------");

        // Lomuto
        int[] copia1 = Arrays.copyOf(datos, datos.length);
        QuickSelectLomuto.Stats statsL = new QuickSelectLomuto.Stats();
        long iniL = System.currentTimeMillis();
        double medianaL = QuickSelectLomuto.select(copia1, n / 2, statsL);
        double p90L = QuickSelectLomuto.select(copia1, (int)(0.9 * n), statsL);
        double p95L = QuickSelectLomuto.select(copia1, (int)(0.95 * n), statsL);
        long finL = System.currentTimeMillis();
        double memL = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0;
        System.out.printf("%-25s %-12d %-15d %-10d %-10.2f%n",
                "QuickSelect-Lomuto", (finL - iniL), statsL.comparaciones, statsL.swaps, memL);

        // Hoare
        int[] copia2 = Arrays.copyOf(datos, datos.length);
        QuickSelectHoare.Stats statsH = new QuickSelectHoare.Stats();
        long iniH = System.currentTimeMillis();
        double medianaH = QuickSelectHoare.select(copia2, n / 2, statsH);
        double p90H = QuickSelectHoare.select(copia2, (int)(0.9 * n), statsH);
        double p95H = QuickSelectHoare.select(copia2, (int)(0.95 * n), statsH);
        long finH = System.currentTimeMillis();
        double memH = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0;
        System.out.printf("%-25s %-12d %-15d %-10d %-10.2f%n",
                "QuickSelect-Hoare", (finH - iniH), statsH.comparaciones, statsH.swaps, memH);

        // MergeSort
        int[] copia3 = Arrays.copyOf(datos, datos.length);
        MergeSortMedian.Stats statsM = new MergeSortMedian.Stats();
        long iniM = System.currentTimeMillis();
        MergeSortMedian.mergeSort(copia3, 0, copia3.length - 1, statsM);
        double medianaM = MergeSortMedian.median(copia3);
        long finM = System.currentTimeMillis();
        double memM = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0;
        System.out.printf("%-25s %-12d %-15d %-10d %-10.2f%n",
                "MergeSort", (finM - iniM), statsM.comparaciones, statsM.swaps, memM);

        // Sequential Search (validación)
        int buscado = (int) medianaM;
        long iniS = System.currentTimeMillis();
        SequentialSearch.search(copia3, buscado);
        long finS = System.currentTimeMillis();
        double memS = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0;
        System.out.printf("%-25s %-12d %-15s %-10s %-10.2f%n",
                "Búsqueda Secuencial", (finS - iniS), "-", "-", memS);

        System.out.println("------------------------------------------------------------");
        System.out.printf("Mediana MergeSort: %.2f | Mediana QuickSelect: %.2f%n", medianaM, medianaL);
        System.out.printf("Percentil 90 (QuickSelect): %.2f | Percentil 95: %.2f%n", p90L, p95L);
        System.out.println("✅ Cálculo completado correctamente.");
    }
}
