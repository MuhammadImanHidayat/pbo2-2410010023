# P11: Akses Database dengan JDBC

Nama : Muhammad Iman Hidayat
NPM  : 2410010023
Mata Kuliah : Pemrograman Berbasis Objek 2, Pertemuan 11

## 1. Tangkapan Layar Keluaran CrudAnggotaKonsol

![Keluaran bagian 1](screenshots/crud-anggota-1.png)

![Keluaran bagian 2](screenshots/crud-anggota-2.png)

Program menampilkan daftar anggota, menambah anggota uji (NPM 2410099999),
mencari nama, mengubah email, menghapus anggota uji, lalu mencoba menghapus
anggota 2410010001 yang ditolak oleh MySQL.

## 2. Jawaban Eksperimen Praktikum 6

### Eksperimen 1: MySQL dimatikan di Laragon
Muncul pesan `Koneksi gagal: Communications link failure`. Aplikasi tidak
dapat terhubung karena server MySQL sedang mati, sehingga driver JDBC tidak
menerima respons dari server. Kesalahan ini berupa `SQLException` yang
ditangkap blok `catch` di `UjiKoneksi`, sehingga program tidak crash dan hanya
mencetak pesan.

### Eksperimen 2: config.properties diganti nama menjadi config.txt
Terjadi `IllegalStateException` dengan pesan "File config.properties tidak
ditemukan". Exception dilempar dari method `bacaKonfigurasi()` di kelas
`KoneksiDatabase` (dipanggil oleh `KoneksiDatabase.buka()`). Program berhenti
dengan stack trace karena `UjiKoneksi` hanya menangkap `SQLException`, bukan
`IllegalStateException`.

### Eksperimen 3: kode PBO-101 diubah menjadi PBO-001
INSERT ditolak karena kode `PBO-001` sudah dipakai buku lain. Kolom `kode`
pada tabel `buku` memiliki constraint **UNIQUE**, sehingga MySQL menolak data
ganda dan melempar `SQLIntegrityConstraintViolationException` (Duplicate entry
'PBO-001'). Constraint yang bekerja adalah UNIQUE.

### Eksperimen 4: baris ps.setString(1, "%" + kata + "%") dihapus
Terjadi `SQLException`: "No value specified for parameter 1". Query memiliki
satu tanda tanya (`LIKE ?`) yang nilainya belum diisi, sehingga
`executeQuery()` tidak dapat dijalankan dan program berhenti di method
`cariJudul`.

## 3. Penjelasan Penghapusan Anggota 2410010001
MySQL menolak karena anggota tersebut masih dipakai oleh tabel `peminjaman`
melalui foreign key `fk_peminjaman_anggota`. Penolakan ini menjaga integritas
data agar tidak ada data peminjaman yang menunjuk ke anggota yang sudah tidak
ada.

## 4. Deklarasi Penggunaan AI
Saya menggunakan Claude (Anthropic) untuk membantu menemukan penyebab error.
Seluruh kode saya jalankan dan uji sendiri di komputer saya.