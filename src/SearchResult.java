public class SearchResult {
    public final int index; // -1 jika tidak ditemukan
    public final long comparisons;
    public final long executionTimeNs;

    public SearchResult(int index, long comparisons, long executionTimeNs) {
        this.index = index;
        this.comparisons = comparisons;
        this.executionTimeNs = executionTimeNs;
    }

    public boolean isFound() {
        return index != -1;
    }
}