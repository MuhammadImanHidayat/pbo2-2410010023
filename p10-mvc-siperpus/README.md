# P10: Data Buku dengan Pola MVC dan DAO

Nama : [Muhammad Iman Hidayat]
NPM  : [N2410010023]
Kelas: [5 Reg C]

Proyek Maven `p10-mvc-siperpus` untuk mata kuliah Pemrograman Berbasis Objek 2,
Pertemuan 10 (Class Diagram dan Struktur Proyek MVC).

## Struktur Paket

## Struktur Proyek

```
p10-mvc-siperpus/
|-- pom.xml
|-- README.md
|__ src/main/java/id/ac/uniska/pbo2/siperpus/
    |-- AplikasiBuku.java
    |-- model/
    │   |__ Buku.java
    |-- dao/
    │   |-- BukuDao.java
    │   |__ memori/
    │       |__ BukuDaoMemori.java
    |-- view/
    │   |-- BukuTableModel.java
    │   |-- PanelBuku.java
    │   |-- PanelBuku.form
    │   |-- DialogBuku.java
    │   |-- DialogBuku.form
    │   |-- JendelaBuku.java
    │   |__ JendelaBuku.form
    |__ controller/
        |__ BukuController.java
```

## Cara Menjalankan

1. Buka proyek di Apache NetBeans (JDK 21 atau lebih baru).
2. Klik kanan proyek, pilih **Clean and Build**.
3. Klik kanan `AplikasiBuku.java`, pilih **Run File**.

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1: `new BukuDaoMemori()` menggantikan `BukuDaoMemori.denganContoh()`
- **Yang tampil:** [tuliskan apa yang kamu lihat saat aplikasi dibuka]
- **Kelas yang perlu diubah:** [tuliskan kelas apa saja, dan alasannya]

### Eksperimen 2: Menambah buku berkode PBO-001
- **Pengamatan:** [pesan apa yang muncul, dan apa isi dialog setelah pesan ditutup]
- **Penjelasan:** [bagian controller mana yang membuat hal ini terjadi]

### Eksperimen 3: Memindahkan `dao.hapus` ke `PanelBuku`
- **Kelas yang harus diimpor:** [PanelBuku]
- **Mengapa melanggar MVC:** [Tugas view hanya menyusun komponen dan menampilkan
  data]

### Eksperimen 4: Menambah `List<Buku> stokHabis();` pada `BukuDao`
- **Kelas yang gagal dikompilasi:** [BukuDaoMemori]
- **Alasan:** [BukuDaoMemori mengimplementasikan `BukuDao`,
  sehingga wajib menulis isi semua method yang ada di interface]

### Eksperimen 5: Tombol Cetak tanpa event
- **Kelas yang perlu diubah:** [BukuController]
- **Mengapa bukan `PanelBuku`:** [PanelBuku adalah view, sehingga hanya
  bertugas menyusun komponen dan menampilkan data]

## Deklarasi Penggunaan AI
Alat AI yang dipakai: Claude (Anthropic).
Keperluan: memahami isi modul, mendapatkan panduan langkah pengerjaan, dan
contoh kode untuk kelas model, DAO, view, dan controller. Kode sudah saya
jalankan dan uji sendiri, dan jawaban eksperimen berasal dari hasil
pengamatan saya.