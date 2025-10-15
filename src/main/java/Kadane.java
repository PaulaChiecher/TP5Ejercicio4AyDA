public class Kadane {

    public static Result maxSubarray(int[] arr) {
        int maxActual = arr[0];
        int maxGlobal = arr[0];
        int inicioTemp = 0, inicio = 0, fin = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxActual + arr[i]) {
                maxActual = arr[i];
                inicioTemp = i;
            } else {
                maxActual += arr[i];
            }

            if (maxActual > maxGlobal) {
                maxGlobal = maxActual;
                inicio = inicioTemp;
                fin = i;
            }
        }
        return new Result(maxGlobal, inicio, fin);
    }

    public static class Result {
        public int maxSum, start, end;

        public Result(int maxSum, int start, int end) {
            this.maxSum = maxSum;
            this.start = start;
            this.end = end;
        }
    }
}

