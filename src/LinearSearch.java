public class LinearSearch {

    public static SearchResult search(int[] arr, int target) {
        long comparisons = 0;
        long startTime = System.nanoTime();

        int foundIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                foundIndex = i;
                break;
            }
        }

        long endTime = System.nanoTime();
        return new SearchResult(foundIndex, comparisons, endTime - startTime);
    }
}