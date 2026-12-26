public class BubbleSort {
    private static long comparisons;
    private static long swaps;

    public static SortResult sort(int[] input) {
        int[] arr = DataConditionHelper.copyArray(input);
        comparisons = 0;
        swaps = 0;

        long startTime = System.nanoTime();
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

        long endTime = System.nanoTime();
        return new SortResult(arr, comparisons, swaps, endTime - startTime);
    }
}