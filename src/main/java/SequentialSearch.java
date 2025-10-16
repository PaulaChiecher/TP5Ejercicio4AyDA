public class SequentialSearch {

    public static int search(int[] arr, int target) {
        for (int value : arr) {
            if (value == target) return value;
        }
        return -1;
    }
}
