public class MergeSortMedian {

    public static class Stats {
        public long comparaciones = 0;
        public long swaps = 0;
    }

    public static void mergeSort(int[] arr, int low, int high, Stats stats) {
        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(arr, low, mid, stats);
            mergeSort(arr, mid + 1, high, stats);
            merge(arr, low, mid, high, stats);
        }
    }

    private static void merge(int[] arr, int low, int mid, int high, Stats stats) {
        int n1 = mid - low + 1;
        int n2 = high - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[low + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = low;
        while (i < n1 && j < n2) {
            stats.comparaciones++;
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
                stats.swaps++;
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static double median(int[] arr) {
        int mid = arr.length / 2;
        if (arr.length % 2 == 0)
            return (arr[mid - 1] + arr[mid]) / 2.0;
        else
            return arr[mid];
    }
}
