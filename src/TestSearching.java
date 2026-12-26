public class TestSearching {
    public static void main(String[] args) {
        int[] dataUtama = DataGenerator.generateData(10000);
        int[] sizes = {100, 1000, 5000, 10000};

        for (int n : sizes) {
            int[] base = DataGenerator.ambilSebagianData(dataUtama, n);
            int[] sorted = DataConditionHelper.toAscending(base);

            int targetAwal = sorted[0];
            int targetTengah = sorted[sorted.length / 2];
            int targetAkhir = sorted[sorted.length - 1];
            int targetTidakAda = -1;

            int[] targets = {targetAwal, targetTengah, targetAkhir, targetTidakAda};
            String[] labels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};

            System.out.println("==========================================");
            System.out.println("Ukuran data terurut (ascending): " + n);

            for (int i = 0; i < targets.length; i++) {
                int target = targets[i];
                SearchResult lin = LinearSearch.search(sorted, target);
                SearchResult inter = InterpolationSearch.search(sorted, target);

                System.out.println("--- Target " + labels[i] + " (nilai: " + target + ") ---");
                printResult("Linear Search", lin);
                printResult("Interpolation Search", inter);
            }
        }
    }

    private static void printResult(String nama, SearchResult res) {
        if (res.isFound()) {
            System.out.printf("%-20s -> Ditemukan di indeks %-5d | Perbandingan: %-6d | Waktu: %d ns%n",
                    nama, res.index, res.comparisons, res.executionTimeNs);
        } else {
            System.out.printf("%-20s -> Target tidak ditemukan dalam array | Perbandingan: %-6d | Waktu: %d ns%n",
                    nama, res.comparisons, res.executionTimeNs);
        }
    }
}