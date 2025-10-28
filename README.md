# Program Penghitung Biaya Parkir

Program ini dibuat untuk menghitung total biaya parkir kendaraan berdasarkan jenis dan lama parkir.  
Program ini merupakan hasil refactoring dari tugas **Modul 2**.

---

## Deskripsi Program
Program ini meminta input dari pengguna berupa:
- Jenis kendaraan (mobil atau motor)
- Lama parkir (dalam jam)

Lalu menghitung total biaya parkir sesuai tarif yang berlaku.

---

## Struktur Program
Program terdiri dari tiga kelas utama:

| Kelas | Fungsi |
|-------|---------|
| **Main** | Menjalankan program utama, menerima input pengguna, dan menampilkan hasil. |
| **TarifKendaraan** | Menghitung tarif berdasarkan jenis kendaraan (mobil/motor). |
| **PenghitungBiayaParkir** | Menyimpan tarif dasar dan menentukan total biaya berdasarkan jenis kendaraan. |

---

## Rumus Perhitungan
1. **Mobil**
    - ≤ 2 jam → Rp 5.000
    - > 2 jam & ≤ 5 jam → Rp 5.000 + (lama parkir - 2) × Rp 3.000
    - > 5 jam → tambahan Rp 2.000/jam setelah 5 jam

2. **Motor**
    - ≤ 2 jam → Rp 3.000
    - > 2 jam & ≤ 5 jam → Rp 3.000 + (lama parkir - 2) × Rp 2.000
    - > 5 jam → tambahan Rp 1.000/jam setelah 5 jam

---

##  Cara Menjalankan
1. Buka project di IDE (IntelliJ / NetBeans / VS Code)
2. Jalankan file `Main.java`
3. Masukkan:
    - Jenis kendaraan: `mobil` atau `motor`
    - Lama parkir dalam jam
4. Lihat hasil total biaya parkir di layar

---

## Contoh Output
=== Program Penghitung Biaya Parkir ===
Masukkan jenis kendaraan (mobil/motor): motor
Masukkan lama parkir (jam): 2
Total biaya parkir: Rp 3000
