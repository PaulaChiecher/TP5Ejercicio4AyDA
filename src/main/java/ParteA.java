public class ParteA {

    public void ejecutar() {
        int n = 200_000;
        int[] utilidades = DataGenerator.generateProfitArray(n, -500, 500);

        long inicio = System.currentTimeMillis();
        Kadane.Result mejor = Kadane.maxSubarray(utilidades);
        long fin = System.currentTimeMillis();

        System.out.println("\n📈 Resultados Parte A");
        System.out.println("----------------------");
        System.out.println("Valor máximo del periodo: " + mejor.maxSum);
        System.out.println("Índice inicio: " + mejor.start);
        System.out.println("Índice fin: " + mejor.end);
        System.out.println("Tiempo total: " + (fin - inicio) + " ms");
    }
}
