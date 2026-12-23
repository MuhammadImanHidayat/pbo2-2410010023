# P12 - Integrasi GUI dan Database dengan DAO

**Nama** : Muhammad Iman Hidayat
**NIM**  : 2410010023
**Mata Kuliah** : Pemrograman Berbasis Objek 2 (TIF1508)

![Hasil eksperimen 2](screenshot/eksperimen2.png)

## Deskripsi

Proyek SiPerpus pada Pertemuan 10 yang menyimpan data buku di memori (`BukuDaoMemori`)
dikembangkan agar menyimpan data di MySQL melalui `BukuDaoJdbc`. Lapisan view dan controller
tidak diubah, hanya baris pembuatan DAO di `AplikasiBuku` yang diganti.

## Cara Menjalankan

1. Aktifkan MySQL di Laragon dan pastikan database `pbo2_perpustakaan` sudah dibuat.
2. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan isinya.
3. Jalankan `AplikasiBuku.java` melalui Apache NetBeans.

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1: Tambah buku, tutup aplikasi, lalu jalankan lagi

Buku yang saya tambahkan **tetap ada** setelah aplikasi ditutup dan dijalankan ulang.
Hal ini terjadi karena data disimpan permanen di tabel `buku` pada MySQL. Pada aplikasi
Pertemuan 10, data disimpan di `List` dalam memori sehingga hilang setiap aplikasi ditutup
dan kembali ke data contoh.

### Eksperimen 2: Menghapus buku PBO-001

Penghapusan **ditolak** dan muncul pesan "Buku tidak dapat dihapus karena sudah memiliki
riwayat peminjaman." Penolakan berasal dari **foreign key** di MySQL, karena buku PBO-001
sudah dipakai oleh tabel peminjaman. MySQL melempar `SQLIntegrityConstraintViolationException`,
lalu `BukuDaoJdbc.hapus()` menangkapnya dan membungkusnya menjadi `DataAksesException`
dengan pesan yang mudah dipahami. Pesan tersebut ditulis di `BukuDaoJdbc` dan ditampilkan
kepada pengguna oleh `BukuController` melalui method `jalankan()` dan `view.tampilkanKesalahan()`.

### Eksperimen 3: MySQL dimatikan, lalu klik Cari

Muncul kotak pesan **"Data buku gagal dibaca."** disertai detail penyebab
(`Communications link failure`). Aplikasi **tidak berhenti** (tidak crash).
`SQLException` dari JDBC dibungkus menjadi `DataAksesException` di `BukuDaoJdbc`, lalu
ditangkap oleh `jalankan()` di controller dan diubah menjadi pesan untuk pengguna.
Setelah itu MySQL saya aktifkan kembali.

### Eksperimen 4: UPDATE lewat HeidiSQL, lalu klik Cari

Judul buku GIT-001 di tabel aplikasi **langsung berubah** menjadi "Pro Git Edisi 2".
Alasannya, setiap tombol Cari memanggil `muatData()` yang menjalankan `SELECT` baru ke
database. Aplikasi tidak menyimpan salinan data, sehingga database menjadi satu-satunya
sumber data dan setiap perubahan di database langsung terlihat. Judul kemudian saya
kembalikan seperti semula.

### Eksperimen 5: Kembali ke `BukuDaoMemori.denganContoh()`

Aplikasi **tetap berjalan** walaupun MySQL dimatikan. Hal ini karena `BukuDaoMemori`
menyimpan data di `List` dalam memori dan tidak mengakses database sama sekali.
Eksperimen ini membuktikan bahwa view dan controller hanya bergantung pada interface
`BukuDao`, sehingga implementasinya dapat diganti tanpa mengubah kelas lain.
Setelah percobaan, kode saya kembalikan menjadi `new BukuDaoJdbc()`.

## Deklarasi Penggunaan AI

Saya menggunakan **Claude** untuk membantu memahami alur kode DAO dan JDBC,
serta menelusuri kesalahan yang muncul saat menjalankan proyek (misalnya konfigurasi
`pom.xml` dan lokasi `config.properties`). Seluruh kode saya jalankan, uji, dan eksperimennya
saya amati sendiri.