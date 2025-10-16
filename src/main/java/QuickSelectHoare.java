public class QuickSelectHoare {

    public static class Stats {
        public long comparaciones = 0;
        public long swaps = 0;
    }

    public static int select(int[] arr, int k, Stats stats) {
        int low = 0, high = arr.length - 1;
        while (true) {
            int p = partition(arr, low, high, stats);
            if (k <= p) high = p;
            else low = p + 1;
            if (low >= high) return arr[k];
        }
    }

    private static int partition(int[] arr, int low, int high, Stats stats) {
        int pivot = arr[(low + high) / 2];
        int i = low - 1;
        int j = high + 1;
        while (true) {
            do { i++; stats.comparaciones++; } while (arr[i] < pivot);
            do { j--; stats.comparaciones++; } while (arr[j] > pivot);
            if (i >= j) return j;
            swap(arr, i, j, stats);
        }
    }

    private static void swap(int[] arr, int i, int j, Stats stats) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        stats.swaps++;
    }
}
