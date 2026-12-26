public class InterpolationSearch {

    public static SearchResult search(int[] sortedArr, int target) {
        long comparisons = 0;
        long startTime = System.nanoTime();

        int low = 0;
        int high = sortedArr.length - 1;
        int foundIndex = -1;

        while (low <= high && target >= sortedArr[low] && target <= sortedArr[high]) {
            if (low == high) {
                comparisons++;
                if (sortedArr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            long rangeVal = (long) sortedArr[high] - sortedArr[low];
            if (rangeVal == 0) {
                comparisons++;
                if (sortedArr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            long posLong = low + (((long) (target - sortedArr[low]) * (high - low)) / rangeVal);
            int pos = (int) posLong;
            if (pos < low) pos = low;
            if (pos > high) pos = high;

            comparisons++;
            if (sortedArr[pos] == target) {
                foundIndex = pos;
                break;
            }

            comparisons++;
            if (sortedArr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        long endTime = System.nanoTime();
        return new SearchResult(foundIndex, comparisons, endTime - startTime);
    }
}