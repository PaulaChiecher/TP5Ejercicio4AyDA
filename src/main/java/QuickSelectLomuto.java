public class QuickSelectLomuto {

    public static class Stats {
        public long comparaciones = 0;
        public long swaps = 0;
    }

    public static int select(int[] arr, int k, Stats stats) {
        int low = 0, high = arr.length - 1;
        while (low < high) {
            int p = partition(arr, low, high, stats);
            if (k == p) return arr[p];
            else if (k < p) high = p - 1;
            else low = p + 1;
        }
        return arr[low];
    }

    private static int partition(int[] arr, int low, int high, Stats stats) {
        int pivot = arr[high];
        int i = low;
        for (int j = low; j < high; j++) {
            stats.comparaciones++;
            if (arr[j] < pivot) {
                swap(arr, i, j, stats);
                i++;
            }
        }
        swap(arr, i, high, stats);
        return i;
    }

    private static void swap(int[] arr, int i, int j, Stats stats) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        stats.swaps++;
    }
}
