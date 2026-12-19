# P13 - Exception Handling dan Unit Test

Nama : Muhammad Iman Hidayat
NPM  : 2410010023

## 1. Screenshot Test Results

![Test Results](screenshot-test-results.png)

Panel Test Results menunjukkan 33 test lulus tanpa mengubah file test
(17 ValidatorTest, 12 PeminjamanServiceTest, 4 PerpanjanganTest).

## 2. Catatan Hasil Eksperimen Praktikum 6

Setiap eksperimen dilakukan satu per satu. Setelah hasilnya dicatat, kode
dikembalikan seperti semula.

| No | Perubahan | Test yang gagal dan pesannya | Penyebab dan artinya |
|----|-----------|------------------------------|----------------------|
| 1 | `DENDA_PER_HARI` diubah menjadi 2000 | 3 test gagal: `kembaliTerlambatDikenaiDenda` (expected 3000 but was 6000) dan `hitungDendaSesuaiHariTerlambat` pada 1 hari (expected 1000 but was 2000) dan 5 hari (expected 5000 but was 10000) | Test menuliskan tarif Rp1.000 per hari sebagai nilai harapan, sehingga perubahan tarif langsung ketahuan. Test dengan denda 0 tetap lulus. |
| 2 | `Math.max(0, hariTerlambat) * DENDA_PER_HARI` diganti `hariTerlambat * DENDA_PER_HARI` | 1 test gagal: `hitungDendaSesuaiHariTerlambat` pada -2 hari (expected 0 but was -2000) | Pengembalian sebelum jatuh tempo menghasilkan selisih negatif. Tanpa `Math.max`, denda menjadi negatif. Test membuktikan perlunya batas minimal 0. |
| 3 | Pengecekan `sudahKembali()` pada `kembalikan` dijadikan komentar | 1 test gagal: `kembalikanDuaKaliDitolak` (Expected AturanPeminjamanException to be thrown, but nothing was thrown) | Tanpa pengecekan, buku bisa dikembalikan berkali-kali dan stok bertambah setiap kali. |
| 4 | Anotasi `@BeforeEach` pada `PeminjamanServiceTest` dihapus | 8 test bermasalah: 7 error `NullPointerException` dan 1 failure (`pinjamDitolakJikaAnggotaTidakAda`, expected AturanPeminjamanException but was NullPointerException). Test `hitungDenda` tetap lulus. | `siapkanData()` tidak dijalankan, sehingga `service`, `bukuDao`, `buku`, dan `anggota` bernilai null. `@BeforeEach` memastikan setiap test mulai dari data yang sama. |

Kesimpulan: unit test bekerja sebagai pengaman. Perubahan kecil yang merusak
aturan bisnis langsung ketahuan dan pesan kegagalan menunjuk bagian yang salah.

## 3. Deklarasi Penggunaan AI

Alat yang dipakai: Claude (Anthropic).

Keperluan: memahami langkah pengerjaan modul, membantu menyusun method
`perpanjang`, memperbaiki kesalahan kompilasi, dan menyusun kerangka catatan
eksperimen. Seluruh kode saya jalankan dan uji sendiri, dan hasil eksperimen
dicatat dari hasil pengujian di komputer saya.