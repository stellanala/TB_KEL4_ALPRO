# Tugas Besar Algoritma & Pemrograman — Kelompok 4

Analisis perbandingan algoritma **Sorting** (*Bubble Sort* & *Quick Sort*) dan **Searching** (*Linear Search* & *Interpolation Search*) dengan studi kasus **harga tiket transportasi** (rentang `50.000`–`2.000.000`).

## Anggota Kelompok 4
- **Atha Syahputra Rosidi / 202510370110140**
- **Bima Nalasakti Nugraha / 202510370110143**
- **Muhammad Rabil Keano Azario / 202510370110138**

## Struktur Folder
- `src/` — Kode sumber Java (`DataGenerator`, `BubbleSort`, `QuickSort`, `LinearSearch`, `InterpolationSearch`, helper, hasil, `BenchmarkRunner`, `TestSorting`, `TestSearching`)
- `scripts/` — Skrip visualisasi Python (`plot_grafik.py`)
- `results/` — CSV hasil benchmark (24 baris sorting, 32 baris searching) serta grafik perbandingan (linear & log)
- `docs/` — Dokumen laporan akhir (`.gitkeep` sementara)
- `.gitignore` — Aturan pengecualian file kompilasi/cache
- `README.md` — Dokumentasi proyek

## Cara Menjalankan
Kompilasi dan uji kode Java ke folder `out/`:

``` powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out .\src\*.java
java -cp out DataGenerator
java -cp out TestSorting
java -cp out TestSearching
```

Visualisasi Grafik :
python .\scripts\plot_grafik.py

## Catatan Pengujian
- Ukuran dataset: 100, 1.000, 5.000, 10.000 (kondisi Random, Ascending, Descending).
- Metrik: rata-rata 5x pengulangan menggunakan System.nanoTime() dan jumlah perbandingan.