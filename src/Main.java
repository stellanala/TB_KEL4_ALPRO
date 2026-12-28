public class Main {

    public static void main(String[] args) {
        long startNs = System.nanoTime();

        System.out.println("====================================================");
        System.out.println("TB ALPRO KELOMPOK 4 - BENCHMARK TIKET TRANSPORTASI");
        System.out.println("====================================================");

        runStep("1. DataGenerator", () -> DataGenerator.main(new String[0]));
        runStep("2. TestSorting", () -> TestSorting.main(new String[0]));
        runStep("3. TestSearching", () -> TestSearching.main(new String[0]));

        // Jika BenchmarkRunner memiliki method statis khusus (mis. runAll() atau main),
        // panggil di sini setelah mengecek signature publiknya di src/BenchmarkRunner.java.
        System.out.println("\n[INFO] Cek method publik di BenchmarkRunner.java jika ingin memanggil runner utamanya langsung.");

        double elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0;
        System.out.println("----------------------------------------------------");
        System.out.printf("Ringkasan: seluruh tahapan selesai dalam %.2f ms%n", elapsedMs);
        System.out.println("Cek output CSV & grafik di folder: results/");
        System.out.println("====================================================");
    }

    private static void runStep(String label, Runnable task) {
        System.out.println("\n--- " + label + " ---");
        long t0 = System.nanoTime();
        task.run();
        double ms = (System.nanoTime() - t0) / 1_000_000.0;
        System.out.printf("[%s] Selesai (%.2f ms)%n", label, ms);
    }
}