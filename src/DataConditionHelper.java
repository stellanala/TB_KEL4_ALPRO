import java.util.Arrays;

public class DataConditionHelper {

    public static int[] copyArray(int[] source) {
        return Arrays.copyOf(source, source.length);
    }

    public static int[] toAscending(int[] source) {
        int[] arr = copyArray(source);
        Arrays.sort(arr);
        return arr;
    }

    public static int[] toDescending(int[] source) {
        int[] arr = toAscending(source);
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return arr;
    }

    public static void printPreview(String label, int[] arr, int limit) {
        int n = Math.min(limit, arr.length);
        System.out.print(label + " (menampilkan " + n + " dari " + arr.length + "): [");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1) System.out.print(", ");
        }
        if (arr.length > limit) System.out.print(", ...");
        System.out.println("]");
    }

    public static boolean isSortedAscending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }
}