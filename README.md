# Program Penghitung Biaya Parkir

Program ini dibuat untuk menghitung total biaya parkir kendaraan berdasarkan jenis dan lama parkir.  
Program ini merupakan hasil refactoring dari tugas **Modul 2** dan telah ditambahkan fitur **diskon 10% untuk member**.

---

## Deskripsi Program
Program ini meminta input dari pengguna berupa:
- Jenis kendaraan (**mobil** atau **motor**)
- Lama parkir (**dalam jam**)
- Status **keanggotaan (member)**

Program kemudian menghitung total biaya parkir sesuai tarif yang berlaku,  
dan memberikan **diskon 10%** jika pengguna adalah **member**.

---

## Struktur Program
Program terdiri dari tiga kelas utama:

| Kelas | Fungsi |
|-------|---------|
| **Main** | Menjalankan program utama, menerima input pengguna, dan menampilkan hasil. |
| **TarifKendaraan** | Menghitung tarif berdasarkan jenis kendaraan (mobil/motor). |
| **PenghitungBiayaParkir** | Menyimpan tarif dasar, menghitung total biaya, dan menerapkan diskon untuk member. |

---

## Rumus Perhitungan
### **Mobil**
- ≤ 2 jam → Rp 5.000
- > 2 jam & ≤ 5 jam → Rp 5.000 + (lama parkir - 2) × Rp 3.000
- > 5 jam → Rp 5.000 + (3 × Rp 3.000) + (lama parkir - 5) × Rp 2.000

### **Motor**
- ≤ 2 jam → Rp 3.000
- > 2 jam & ≤ 5 jam → Rp 3.000 + (lama parkir - 2) × Rp 2.000
- > 5 jam → Rp 3.000 + (3 × Rp 2.000) + (lama parkir - 5) × Rp 1.000

### **Diskon Member**
Jika pengguna adalah **member**, maka:
