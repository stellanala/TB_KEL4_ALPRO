import java.util.Random;

public class DataGenerator {

    // Method untuk menghasilkan dataset utama 10.000 elemen (Random seed 42)
    public static int[] generateData(int jumlahData) {
        int studiKasus = 4; // 4 = Tiket Transportasi
        Random rand = new Random(42);
        int[] data = new int[jumlahData];

        int nilaiMinimum = 0;
        int nilaiMaksimum = 0;

        switch (studiKasus) {
            case 4:
                nilaiMinimum = 50000;
                nilaiMaksimum = 2000000;
                break;
            default:
                throw new IllegalArgumentException("Studi kasus tidak valid.");
        }

        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }
        return data;
    }

    // Method untuk memotong array utama sesuai ukuran uji (100, 1000, 5000, 10000)
    public static int[] ambilSebagianData(int[] dataUtama, int ukuran) {
        int[] hasil = new int[ukuran];
        for (int i = 0; i < ukuran; i++) {
            hasil[i] = dataUtama[i];
        }
        return hasil;
    }

    public static void main(String[] args) {
        int jumlahData = 10000;
        int[] data = generateData(jumlahData);

        String namaKasus = "Tiket Transportasi";
        String atribut = "Harga Tiket (Rp)";

        System.out.println("STUDI KASUS: " + namaKasus);
        System.out.println("Atribut: " + atribut);
        System.out.println("Jumlah data: " + jumlahData);

        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + " ");
        }

        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }

        System.out.println("\n\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);

        // Pembagian dataset sesuai ketentuan panduan
        int[] data100 = ambilSebagianData(data, 100);
        int[] data1000 = ambilSebagianData(data, 1000);
        int[] data5000 = ambilSebagianData(data, 5000);
        int[] data10000 = ambilSebagianData(data, 10000);

        System.out.println("\nDataset siap dibagi:");
        System.out.println("data100   : " + data100.length + " elemen");
        System.out.println("data1000  : " + data1000.length + " elemen");
        System.out.println("data5000  : " + data5000.length + " elemen");
        System.out.println("data10000 : " + data10000.length + " elemen");
    }
}