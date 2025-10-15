public class ParteC {

    public void ejecutar() {
        int n = 500_000;
        int[] utilidades = DataGenerator.generateProfitArray(n, -1000, 1000);

        long inicio = System.currentTimeMillis();
        double mediana = Percentiles.quickSelectPercentile(utilidades, 50);
        double p90 = Percentiles.quickSelectPercentile(utilidades, 90);
        double p95 = Percentiles.quickSelectPercentile(utilidades, 95);
        long fin = System.currentTimeMillis();

        double memoria = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0;

        System.out.println("\n📊 Resultados Parte C — Mediana y Percentiles");
        System.out.println("--------------------------------------------");
        System.out.println("Mediana (p50): " + mediana);
        System.out.println("p90: " + p90);
        System.out.println("p95: " + p95);
        System.out.println("Tiempo total: " + (fin - inicio) + " ms");
        System.out.printf("Memoria utilizada: %.2f KB%n", memoria);
    }
}
