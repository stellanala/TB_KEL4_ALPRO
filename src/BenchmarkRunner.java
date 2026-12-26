import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class BenchmarkRunner {
    private static final int[] SIZES = {100, 1000, 5000, 10000};
    private static final int REPEATS = 5;

    public static void main(String[] args) {
        int[] dataUtama = DataGenerator.generateData(10000);

        try (
            PrintWriter sortCsv = new PrintWriter(new FileWriter("hasil_sorting_kelompok4.csv"));
            PrintWriter searchCsv = new PrintWriter(new FileWriter("hasil_searching_kelompok4.csv"))
        ) {
            sortCsv.println("Algoritma,Ukuran,Kondisi,RataRataWaktuNs,Perbandingan");
            searchCsv.println("Algoritma,Ukuran,PosisiTarget,RataRataWaktuNs,Perbandingan");

            for (int n : SIZES) {
                int[] base = DataGenerator.ambilSebagianData(dataUtama, n);
                int[] asc = DataConditionHelper.toAscending(base);
                int[] desc = DataConditionHelper.toDescending(base);

                // 1. Benchmark Sorting (Random, Ascending, Descending)
                runSortBenchmark(sortCsv, "Bubble Sort", n, "Random", base);
                runSortBenchmark(sortCsv, "Quick Sort", n, "Random", base);

                runSortBenchmark(sortCsv, "Bubble Sort", n, "Ascending", asc);
                runSortBenchmark(sortCsv, "Quick Sort", n, "Ascending", asc);

                runSortBenchmark(sortCsv, "Bubble Sort", n, "Descending", desc);
                runSortBenchmark(sortCsv, "Quick Sort", n, "Descending", desc);

                // 2. Benchmark Searching pada array terurut ascending (target identik)
                int targetAwal = asc[0];
                int targetTengah = asc[n / 2];
                int targetAkhir = asc[n - 1];
                int targetTidakAda = -1;

                runSearchBenchmark(searchCsv, "Linear Search", n, "Awal", asc, targetAwal);
                runSearchBenchmark(searchCsv, "Interpolation Search", n, "Awal", asc, targetAwal);

                runSearchBenchmark(searchCsv, "Linear Search", n, "Tengah", asc, targetTengah);
                runSearchBenchmark(searchCsv, "Interpolation Search", n, "Tengah", asc, targetTengah);

                runSearchBenchmark(searchCsv, "Linear Search", n, "Akhir", asc, targetAkhir);
                runSearchBenchmark(searchCsv, "Interpolation Search", n, "Akhir", asc, targetAkhir);

                runSearchBenchmark(searchCsv, "Linear Search", n, "Tidak ditemukan", asc, targetTidakAda);
                runSearchBenchmark(searchCsv, "Interpolation Search", n, "Tidak ditemukan", asc, targetTidakAda);
            }

            System.out.println("Selesai! File CSV tersimpan:");
            System.out.println("- hasil_sorting_kelompok4.csv");
            System.out.println("- hasil_searching_kelompok4.csv");
        } catch (IOException e) {
            System.err.println("Gagal menulis CSV: " + e.getMessage());
        }
    }

    private static void runSortBenchmark(PrintWriter out, String algo, int n, String kondisi, int[] source) {
        long totalTime = 0;
        long totalComp = 0;

        for (int r = 0; r < REPEATS; r++) {
            int[] salinan = DataConditionHelper.copyArray(source);
            SortResult res = algo.equals("Bubble Sort")
                    ? BubbleSort.sort(salinan)
                    : QuickSort.sort(salinan);
            totalTime += res.executionTimeNs;
            totalComp += res.comparisons;
        }

        double avgTime = (double) totalTime / REPEATS;
        long avgComp = totalComp / REPEATS;
        out.printf("%s,%d,%s,%.2f,%d%n", algo, n, kondisi, avgTime, avgComp);
        System.out.printf("[SORT] %-11s | n=%-5d | %-9s | avg=%.2f ns | comp=%d%n",
                algo, n, kondisi, avgTime, avgComp);
    }

    private static void runSearchBenchmark(PrintWriter out, String algo, int n, String posisi, int[] sortedArr, int target) {
        long totalTime = 0;
        long totalComp = 0;

        for (int r = 0; r < REPEATS; r++) {
            SearchResult res = algo.equals("Linear Search")
                    ? LinearSearch.search(sortedArr, target)
                    : InterpolationSearch.search(sortedArr, target);
            totalTime += res.executionTimeNs;
            totalComp += res.comparisons;
        }

        double avgTime = (double) totalTime / REPEATS;
        long avgComp = totalComp / REPEATS;
        out.printf("%s,%d,%s,%.2f,%d%n", algo, n, posisi, avgTime, avgComp);
    }
}