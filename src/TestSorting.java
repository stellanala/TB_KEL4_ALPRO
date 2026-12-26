public class TestSorting {
    public static void main(String[] args) {
        int[] dataUtama = DataGenerator.generateData(10000);
        int[] sizes = {100, 1000, 5000, 10000};

        for (int n : sizes) {
            int[] base = DataGenerator.ambilSebagianData(dataUtama, n);
            int[][] datasets = {
                base,
                DataConditionHelper.toAscending(base),
                DataConditionHelper.toDescending(base)
            };
            String[] conditions = {"Random", "Ascending", "Descending"};

            for (int i = 0; i < datasets.length; i++) {
                int[] current = datasets[i];
                String cond = conditions[i];

                System.out.println("==========================================");
                System.out.println("Ukuran: " + n + " | Kondisi: " + cond);
                DataConditionHelper.printPreview("Sebelum Sorting", current, 10);

                SortResult bubbleRes = BubbleSort.sort(current);
                boolean bubbleValid = DataConditionHelper.isSortedAscending(bubbleRes.sortedData);
                DataConditionHelper.printPreview("Sesudah Bubble Sort", bubbleRes.sortedData, 10);
                System.out.printf("Bubble Sort -> Valid: %s | Perbandingan: %d | Waktu: %d ns%n",
                        bubbleValid, bubbleRes.comparisons, bubbleRes.executionTimeNs);

                SortResult quickRes = QuickSort.sort(current);
                boolean quickValid = DataConditionHelper.isSortedAscending(quickRes.sortedData);
                DataConditionHelper.printPreview("Sesudah Quick Sort", quickRes.sortedData, 10);
                System.out.printf("Quick Sort  -> Valid: %s | Perbandingan: %d | Waktu: %d ns%n",
                        quickValid, quickRes.comparisons, quickRes.executionTimeNs);

                if (!bubbleValid || !quickValid) {
                    System.err.println("PERINGATAN: Hasil sorting tidak terurut ascending!");
                }
            }
        }
    }
}