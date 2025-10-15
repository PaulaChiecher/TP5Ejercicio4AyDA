import java.util.*;

public class TopKSubarrays {

    public static List<Kadane.Result> topK(int[] arr, int k) {
        List<Kadane.Result> resultados = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            Kadane.Result r = Kadane.maxSubarray(arr);
            resultados.add(r);
            for (int j = r.start; j <= r.end && j < arr.length; j++) {
                arr[j] = 0; // anula el subarreglo encontrado
            }
        }

        return resultados;
    }
}
