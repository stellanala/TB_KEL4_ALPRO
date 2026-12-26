public class SortResult {
    public final int[] sortedData;
    public final long comparisons;
    public final long swaps;
    public final long executionTimeNs;

    public SortResult(int[] sortedData, long comparisons, long swaps, long executionTimeNs) {
        this.sortedData = sortedData;
        this.comparisons = comparisons;
        this.swaps = swaps;
        this.executionTimeNs = executionTimeNs;
    }
}