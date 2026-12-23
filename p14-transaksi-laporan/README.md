# p14-transaksi-laporan

Tugas 14 Pemrograman Berbasis Objek 2: Transaksi, Laporan, dan Uji Kegunaan

Nama: Muhammad Iman Hidayat
NPM: 2410010023

## Eksperimen Praktikum 6

### 1. IS NULL diganti = NULL
Tabel "buku yang belum dikembalikan" menjadi kosong tanpa pesan error.
Perbandingan dengan NULL memakai `=` tidak pernah bernilai benar, sehingga
tidak ada baris yang lolos. Untuk memeriksa NULL harus memakai `IS NULL`.

### 2. Meminjam sampai empat kali
Peminjaman keempat ditolak dengan pesan bahwa anggota sudah meminjam 3 buku
dan harus mengembalikan salah satu buku terlebih dahulu. Pesan dibuat oleh
`PeminjamanService` melalui `AturanPeminjamanException`, lalu ditampilkan
lewat `PeminjamanController`.

### 3. Pengembalian setelah jatuh tempo
Denda dihitung Rp1.000 per hari keterlambatan. `PeminjamanService` menambah
stok buku di database. Saat tab Buku dibuka, event `stateChanged` di
`JendelaUtama` memanggil `segarkan` sehingga data buku dimuat ulang tanpa
menekan tombol.

## Eksperimen Tugas 2

### 1. Status Terlambat
Hasil dapat berbeda pada hari lain karena jatuh tempo dibandingkan dengan
tanggal hari ini. Buku yang belum dikembalikan baru dianggap terlambat
setelah jatuh temponya lewat, dan hilang dari daftar ini setelah
dikembalikan.

### 2. SUM pada kolom Denda
Kolom Denda dapat dijumlahkan dengan rumus SUM karena diekspor sebagai angka
(misalnya 3000), bukan teks "Rp3.000".

### 3. Cetak ke PDF
Judul laporan beserta rentang tanggal tampil di bagian atas, dan nomor
halaman tampil di bagian bawah.

## Test Results

39 test lulus.

![Test Lulus](test-lulus.png)

![Test Results](test-results.png)


## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk panduan langkah pengerjaan, sebagian
besar kode Java, dan perbaikan error.