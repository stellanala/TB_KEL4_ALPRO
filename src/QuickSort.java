public class QuickSort {
    private static long comparisons;
    private static long swaps;

    public static SortResult sort(int[] input) {
        int[] arr = DataConditionHelper.copyArray(input);
        comparisons = 0;
        swaps = 0;

        long startTime = System.nanoTime();
        if (arr.length > 1) {
            quickSort(arr, 0, arr.length - 1);
        }
        long endTime = System.nanoTime();

        return new SortResult(arr, comparisons, swaps, endTime - startTime);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low >= high) return;

        int pivotIndex = partition(arr, low, high);
        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
    }

    private static int partition(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        int pivot = arr[mid];

        // Pindahkan pivot ke akhir sementara
        swap(arr, mid, high);

        int i = low;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (arr[j] <= pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, high);
        return i;
    }

    private static void swap(int[] arr, int i, int j) {
        if (i != j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            swaps++;
        }
    }
}