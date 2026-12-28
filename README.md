# 🚆 IMPLEMENTASI DAN ANALISIS PERBANDINGAN ALGORITMA SORTING DAN SEARCHING

## Studi Kasus: Harga Tiket Transportasi — Kelompok 4

---

## 📌 1. DESKRIPSI PROYEK

Proyek ini merupakan Tugas Besar mata kuliah **Algoritma dan Pemrograman** yang bertujuan untuk mengimplementasikan dan menganalisis perbandingan kinerja algoritma Sorting dan Searching menggunakan bahasa pemrograman Java.

Studi kasus yang digunakan adalah **Tiket Transportasi**, yaitu pengolahan data harga tiket dalam satuan Rupiah yang direpresentasikan menggunakan array satu dimensi (`int[]`).

Algoritma Sorting digunakan untuk mengurutkan harga tiket dari harga termurah hingga termahal (*ascending*), sedangkan algoritma Searching digunakan untuk mencari harga tiket tertentu dalam kumpulan data.

Proyek ini membandingkan empat algoritma:

- **Bubble Sort**
- **Quick Sort**
- **Linear Search**
- **Interpolation Search**

Pengujian dilakukan menggunakan beberapa ukuran dataset dan kondisi data untuk mengetahui perbedaan waktu eksekusi, jumlah perbandingan, serta kompleksitas masing-masing algoritma.

## 🎯 2. TUJUAN PROYEK

1. Mengimplementasikan algoritma Sorting dan Searching menggunakan Java.
2. Menerapkan algoritma pada studi kasus harga tiket transportasi.
3. Mengukur waktu eksekusi setiap algoritma.
4. Menghitung jumlah perbandingan dalam proses pengolahan data.
5. Menganalisis kompleksitas waktu dan ruang menggunakan Big-O.
6. Membandingkan performa algoritma berdasarkan hasil eksperimen.
7. Mengetahui pengaruh ukuran dan kondisi dataset terhadap kinerja algoritma.
8. Menyajikan hasil eksperimen dalam bentuk tabel CSV dan grafik visualisasi.

## 🚆 3. STUDI KASUS: TIKET TRANSPORTASI

Sistem menggunakan data harga tiket transportasi sebagai atribut numerik utama.

| Komponen | Keterangan |
|---|---|
| Studi Kasus | Tiket Transportasi |
| Atribut Data | Harga Tiket |
| Satuan | Rupiah (Rp) |
| Tipe Data | `int[]` |
| Jumlah Dataset Utama | 10.000 elemen |
| Nilai Minimum | Rp50.000 |
| Nilai Maksimum | Rp2.000.000 |
| Urutan Sorting | Ascending |
| Sumber Data | `DataGenerator.java` |
| Random Seed | 42 |

### Data Generator

Dataset dibangkitkan secara otomatis menggunakan `DataGenerator.java`.

Penggunaan `Random(42)` bertujuan menghasilkan data yang konsisten sehingga eksperimen dapat direproduksi dengan dataset yang sama.

Ukuran dataset yang digunakan:

- 100 elemen
- 1.000 elemen
- 5.000 elemen
- 10.000 elemen

## ⚙️ 4. ALGORITMA YANG DIGUNAKAN

### 4.1 Sorting

Sorting merupakan proses pengurutan elemen berdasarkan urutan tertentu. Pada proyek ini, pengurutan dilakukan secara ascending.

**A. Bubble Sort**

Bubble Sort bekerja dengan membandingkan dua elemen yang bersebelahan. Apabila elemen pertama lebih besar daripada elemen kedua, keduanya akan ditukar.

Proses tersebut dilakukan berulang kali sampai seluruh data terurut.

Karakteristik:
- Mudah dipahami dan diimplementasikan.
- Menggunakan pertukaran elemen bersebelahan.
- Memiliki mekanisme early exit apabila tidak terjadi pertukaran.
- Kurang efisien untuk dataset berukuran besar.

**B. Quick Sort**

Quick Sort merupakan algoritma pengurutan menggunakan pendekatan *Divide and Conquer*.

Algoritma ini memilih pivot, kemudian membagi elemen menjadi bagian yang lebih kecil dan lebih besar berdasarkan nilai pivot.

Proses tersebut dilakukan secara rekursif hingga seluruh elemen terurut.

Karakteristik:
- Menggunakan metode pivot dan partition.
- Umumnya lebih efisien untuk dataset berukuran besar.
- Menggunakan rekursi.
- Memiliki performa rata-rata yang baik dibandingkan Bubble Sort.

### 4.2 Searching

Searching merupakan proses pencarian nilai tertentu dalam sekumpulan data.

**A. Linear Search**

Linear Search melakukan pencarian dengan memeriksa elemen satu per satu mulai dari indeks pertama hingga target ditemukan atau seluruh elemen selesai diperiksa.

Karakteristik:
- Tidak membutuhkan data terurut.
- Implementasi sederhana.
- Efisien apabila target berada di awal data.
- Membutuhkan lebih banyak pemeriksaan apabila target berada di akhir atau tidak ditemukan.

**B. Interpolation Search**

Interpolation Search merupakan algoritma pencarian yang memperkirakan posisi target berdasarkan nilai target dan rentang nilai pada elemen pertama serta terakhir.

Karakteristik:
- Membutuhkan data yang sudah terurut ascending.
- Menggunakan perhitungan posisi berdasarkan distribusi nilai.
- Sangat efisien pada data terurut dengan distribusi relatif merata.
- Dapat mengalami penurunan performa apabila distribusi data tidak merata.

## 🧪 5. METODOLOGI PENGUJIAN

### 5.1 Ukuran Dataset

| No. | Ukuran Data |
|---|---:|
| 1 | 100 |
| 2 | 1.000 |
| 3 | 5.000 |
| 4 | 10.000 |

### 5.2 Skenario Pengujian Sorting

Pengujian Sorting menggunakan tiga kondisi dataset:

1. Random: Data dalam kondisi acak.
2. Ascending: Data sudah terurut dari kecil ke besar.
3. Descending: Data sudah terurut dari besar ke kecil.

Total skenario:

2 algoritma × 4 ukuran data × 3 kondisi = **24 skenario**.

### 5.3 Skenario Pengujian Searching

Pengujian Searching dilakukan pada array yang sudah terurut ascending dengan empat posisi target:

1. Awal.
2. Tengah.
3. Akhir.
4. Tidak Ditemukan.

Total skenario:

2 algoritma × 4 ukuran data × 4 posisi target = **32 skenario**.

Target tidak ditemukan menggunakan nilai `-1`, yaitu nilai di luar rentang harga tiket.

### 5.4 Pengukuran Kinerja

Pengukuran dilakukan menggunakan metode `System.nanoTime()` pada Java.

Metrik yang dicatat:

- Waktu eksekusi dalam nanosecond (ns).
- Jumlah perbandingan.
- Validasi hasil pengurutan dan pencarian.

Benchmark utama menggunakan rata-rata minimal lima kali pengulangan untuk mengurangi pengaruh variasi waktu eksekusi.

Hasil pengujian disimpan dalam format CSV agar dapat dianalisis dan divisualisasikan.

## 📊 6. RINGKASAN HASIL PENGUJIAN

Berikut merupakan cuplikan hasil pengujian langsung pada dataset berukuran 10.000 elemen.

**Catatan:** Angka waktu berikut merupakan hasil satu kali pengujian (`TestSorting` dan `TestSearching`), bukan rata-rata benchmark lima kali pengulangan.

### 6.1 Hasil Sorting (10.000 Elemen)

| Algoritma | Kondisi | Perbandingan | Waktu (ns) | Valid |
|---|---|---:|---:|---|
| Bubble Sort | Random | 49.991.430 | 193.004.300 | true |
| Bubble Sort | Ascending | 9.999 | 9.600 | true |
| Bubble Sort | Descending | 49.995.000 | 87.233.200 | true |
| Quick Sort | Random | 171.775 | 1.283.800 | true |
| Quick Sort | Ascending | 113.631 | 356.400 | true |
| Quick Sort | Descending | 117.530 | 452.800 | true |

### 6.2 Hasil Searching (10.000 Elemen)

| Algoritma | Posisi Target | Target | Indeks | Perbandingan |
|---|---|---:|---:|---:|
| Linear Search | Awal | 50.558 | 0 | 1 |
| Linear Search | Tengah | 1.027.620 | 5.000 | 5.001 |
| Linear Search | Akhir | 1.999.930 | 9.999 | 10.000 |
| Linear Search | Tidak Ditemukan | -1 | -1 | 10.000 |
| Interpolation Search | Awal | 50.558 | 0 | 1 |
| Interpolation Search | Tengah | 1.027.620 | 5.000 | 5 |
| Interpolation Search | Akhir | 1.999.930 | 9.999 | 1 |
| Interpolation Search | Tidak Ditemukan | -1 | -1 | 0 |

**Catatan:** Interpolation Search menghasilkan 0 perbandingan pada target `-1` karena pemeriksaan batas nilai langsung menghentikan proses sebelum iterasi pencarian dimulai.

Data benchmark lengkap tersedia pada:

- `results/hasil_sorting_kelompok4.csv`
- `results/hasil_searching_kelompok4.csv`

## 📈 7. VISUALISASI HASIL EKSPERIMEN

Visualisasi dibuat menggunakan Python dan Matplotlib untuk memperlihatkan perbedaan performa algoritma Sorting dan Searching.

Terdapat dua jenis skala visualisasi:

### 7.1 Grafik Skala Linear

Grafik skala linear digunakan untuk memperlihatkan perbedaan nilai aktual dan dominasi jumlah perbandingan maupun waktu eksekusi.

![Grafik Perbandingan Skala Linear](results/grafik_perbandingan_kelompok4.png)

### 7.2 Grafik Skala Logaritmik

Grafik skala logaritmik digunakan untuk memperjelas perbedaan performa algoritma yang memiliki rentang nilai sangat jauh.

![Grafik Perbandingan Skala Logaritmik](results/log_grafik_perbandingan_kelompok4.png)

### 7.3 Empat Grafik Perbandingan

Visualisasi mencakup empat aspek utama:

1. Perbandingan waktu eksekusi Sorting.
2. Perbandingan jumlah perbandingan Sorting.
3. Perbandingan waktu eksekusi Searching.
4. Perbandingan jumlah perbandingan Searching.

File grafik dihasilkan melalui `scripts/plot_grafik.py`.

## 📐 8. ANALISIS KOMPLEKSITAS BIG-O

Kompleksitas algoritma digunakan untuk mengetahui bagaimana kebutuhan waktu dan ruang bertambah seiring meningkatnya jumlah data.

| Algoritma | Best Case | Average Case | Worst Case | Space Complexity |
|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) rata-rata |
| Linear Search | O(1) | O(n) | O(n) | O(1) |
| Interpolation Search | O(1) | O(log log n) | O(n) | O(1) |

Keterangan:

- Bubble Sort memiliki kompleksitas terbaik O(n) apabila menggunakan mekanisme early exit dan data sudah terurut.
- Quick Sort memiliki kompleksitas rata-rata O(n log n), tetapi dapat mencapai O(n²) pada kondisi partisi yang tidak seimbang.
- Linear Search memiliki kompleksitas O(n) karena dapat memeriksa seluruh elemen.
- Interpolation Search memiliki kompleksitas rata-rata O(log log n) pada data terurut dengan distribusi relatif merata.

### 8.1 Analisis Sorting

Berdasarkan pengujian pada 10.000 elemen:

- Quick Sort pada kondisi Random menghasilkan 171.775 perbandingan.
- Bubble Sort pada kondisi Random menghasilkan 49.991.430 perbandingan.
- Bubble Sort pada kondisi Ascending hanya membutuhkan 9.999 perbandingan karena mekanisme early exit.

Hasil tersebut menunjukkan bahwa Quick Sort lebih efisien untuk data acak berukuran besar, sedangkan Bubble Sort dapat bekerja dengan baik apabila data sudah terurut.

### 8.2 Analisis Searching

Berdasarkan pengujian pada 10.000 elemen:

- Linear Search membutuhkan 10.000 perbandingan ketika target berada di akhir atau tidak ditemukan.
- Interpolation Search hanya membutuhkan 5 perbandingan ketika target berada di tengah.
- Interpolation Search hanya membutuhkan 1 perbandingan ketika target berada di akhir.

Hasil tersebut menunjukkan bahwa Interpolation Search lebih efisien pada dataset terurut dengan distribusi nilai yang relatif merata.

## 📁 9. STRUKTUR REPOSITORI

```text
TB_KEL4_ALPRO/
│
├── docs/
│   └── Dokumen laporan akhir
│
├── results/
│   ├── hasil_sorting_kelompok4.csv
│   ├── hasil_searching_kelompok4.csv
│   ├── grafik_perbandingan_kelompok4.png
│   └── log_grafik_perbandingan_kelompok4.png
│
├── scripts/
│   └── plot_grafik.py
│
├── src/
│   ├── Main.java
│   ├── DataGenerator.java
│   ├── DataConditionHelper.java
│   ├── SortResult.java
│   ├── SearchResult.java
│   ├── BubbleSort.java
│   ├── QuickSort.java
│   ├── LinearSearch.java
│   ├── InterpolationSearch.java
│   ├── BenchmarkRunner.java
│   ├── TestSorting.java
│   └── TestSearching.java
│
├── .gitignore
└── README.md
```

Keterangan folder:

- `src/`: Menyimpan seluruh kode sumber Java dan program pengujian.
- `scripts/`: Menyimpan skrip Python untuk membuat grafik.
- `results/`: Menyimpan hasil eksperimen CSV dan gambar grafik.
- `docs/`: Menyimpan dokumen laporan akhir.
- `.gitignore`: Mengatur file yang tidak perlu dimasukkan ke repositori.
- `README.md`: Dokumentasi utama proyek.

## 🛠️ 10. TEKNOLOGI YANG DIGUNAKAN

| Teknologi | Kegunaan |
|---|---|
| Java | Implementasi Sorting, Searching, dan Benchmark |
| Python | Pengolahan dan visualisasi hasil eksperimen |
| Matplotlib | Pembuatan grafik |
| VS Code | Lingkungan pengembangan |
| Git | Version Control |
| GitHub | Penyimpanan dan pengelolaan repositori |

## ▶️ 11. CARA MENJALANKAN PROGRAM

### 11.1 Persyaratan

Pastikan perangkat sudah memiliki:

- Java JDK.
- Python 3.
- Visual Studio Code.
- Extension Pack for Java.
- Python dan Matplotlib.

### 11.2 Kompilasi Program Java

Buka terminal PowerShell pada direktori utama proyek, kemudian jalankan:

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out .\src\*.java
```

### 11.3 Menjalankan Program Utama

```powershell
java -cp out Main
```

### 11.4 Menjalankan Pengujian Terpisah

Data Generator:

```powershell
java -cp out DataGenerator
```

Pengujian Sorting:

```powershell
java -cp out TestSorting
```

Pengujian Searching:

```powershell
java -cp out TestSearching
```

Benchmark otomatis:

```powershell
java -cp out BenchmarkRunner
```

Pastikan file CSV hasil benchmark tersimpan di folder `results/` sesuai konfigurasi output program.

### 11.5 Menampilkan Grafik

Pastikan Matplotlib sudah terpasang:

```powershell
python -m pip install matplotlib
```

Kemudian jalankan:

```powershell
python .\scripts\plot_grafik.py
```

Hasil grafik akan disimpan dalam format PNG pada folder `results/` sesuai konfigurasi skrip.

## 👥 12. ANGGOTA KELOMPOK 4

| No. | Nama Anggota | NIM |
|---|---|---|
| 1 | Atha Syahputra Rosidi | 202510370110140 |
| 2 | Bima Nalasakti Nugraha | 202510370110143 |
| 3 | Muhammad Rabil Keano Azario | 202510370110138 |

## 🎓 13. INFORMASI AKADEMIK

| Komponen | Keterangan |
|---|---|
| Mata Kuliah | Algoritma dan Pemrograman |
| Program Studi | Informatika |
| Universitas | Universitas Muhammadiyah Malang |
| Kelompok | Kelompok 4 |
| Tahun Akademik | 2026 |

## 🎥 14. VIDEO DEMONSTRASI

Video demonstrasi proyek dibuat dengan durasi maksimal 5 menit.

Materi demonstrasi meliputi:

1. Pengenalan studi kasus Tiket Transportasi.
2. Penjelasan proses pembangkitan dataset.
3. Demonstrasi Bubble Sort dan Quick Sort.
4. Demonstrasi Linear Search dan Interpolation Search.
5. Pengujian dan pengukuran performa algoritma.
6. Penjelasan hasil CSV dan grafik.
7. Kesimpulan perbandingan algoritma.

**Link Video Demonstrasi:** [Tambahkan link video di sini]

---

## 🏁 15. KESIMPULAN

Berdasarkan implementasi dan pengujian yang telah dilakukan, dapat disimpulkan bahwa setiap algoritma memiliki karakteristik dan tingkat efisiensi yang berbeda.

Quick Sort menunjukkan performa yang lebih baik dibandingkan Bubble Sort pada dataset acak berukuran besar. Sementara itu, Bubble Sort memiliki performa yang cukup baik pada dataset yang sudah terurut karena menggunakan mekanisme early exit.

Pada proses pencarian, Interpolation Search menunjukkan efisiensi yang lebih tinggi dibandingkan Linear Search ketika dataset sudah terurut dan memiliki distribusi nilai relatif merata.

Melalui proyek ini, dapat dipahami bahwa pemilihan algoritma yang tepat sangat berpengaruh terhadap efisiensi pengolahan data, terutama ketika ukuran dataset semakin besar.

---

**Tugas Besar Algoritma dan Pemrograman — Kelompok 4**  
**Universitas Muhammadiyah Malang | Informatika | 2026**