/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.service;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.logging.Logger;

/**
 *
 * @author ASUS
 */
public class PeminjamanService {
    public static final int BATAS_PINJAM = 3;
    public static final int LAMA_PINJAM_HARI = 7;
    public static final long DENDA_PER_HARI = 1000;

    private static final Logger LOG = Logger.getLogger(PeminjamanService.class.getName());

    private final BukuDao bukuDao;
    private final AnggotaDao anggotaDao;
    private final PeminjamanDao peminjamanDao;

    public PeminjamanService(BukuDao bukuDao, AnggotaDao anggotaDao,
            PeminjamanDao peminjamanDao) {
        this.bukuDao = bukuDao;
        this.anggotaDao = anggotaDao;
        this.peminjamanDao = peminjamanDao;
    }

    public Peminjaman pinjam(int anggotaId, int bukuId, LocalDate tanggal)
            throws AturanPeminjamanException {
        Anggota anggota = anggotaDao.cariId(anggotaId);
        if (anggota == null) {
            throw new AturanPeminjamanException("Anggota tidak ditemukan.");
        }
        Buku buku = bukuDao.cariId(bukuId);
        if (buku == null) {
            throw new AturanPeminjamanException("Buku tidak ditemukan.");
        }
        if (buku.stok() <= 0) {
            throw new AturanPeminjamanException(
                    "Stok buku \"" + buku.judul() + "\" sedang habis.");
        }
        if (peminjamanDao.jumlahAktif(anggotaId) >= BATAS_PINJAM) {
            throw new AturanPeminjamanException(anggota.nama() + " sudah meminjam "
                    + BATAS_PINJAM + " buku. Kembalikan salah satu buku terlebih dahulu.");
        }

        Peminjaman baru = peminjamanDao.tambah(new Peminjaman(0, anggotaId, bukuId, tanggal,
                tanggal.plusDays(LAMA_PINJAM_HARI), null, 0));
        bukuDao.ubah(buku.denganStok(buku.stok() - 1));
        LOG.info(() -> "Peminjaman " + baru.id() + ": " + anggota.npm() + " meminjam "
                + buku.kode());
        return baru;
    }

    public long kembalikan(int peminjamanId, LocalDate tanggalKembali)
            throws AturanPeminjamanException {
        Peminjaman peminjaman = peminjamanDao.cariId(peminjamanId);
        if (peminjaman == null) {
            throw new AturanPeminjamanException("Data peminjaman tidak ditemukan.");
        }
        if (peminjaman.sudahKembali()) {
            throw new AturanPeminjamanException("Buku pada peminjaman ini sudah dikembalikan.");
        }
        if (tanggalKembali.isBefore(peminjaman.tanggalPinjam())) {
            throw new AturanPeminjamanException(
                    "Tanggal kembali tidak boleh sebelum tanggal pinjam.");
        }

        long denda = hitungDenda(peminjaman.jatuhTempo(), tanggalKembali);
        peminjamanDao.ubah(peminjaman.selesai(tanggalKembali, denda));
        Buku buku = bukuDao.cariId(peminjaman.bukuId());
        if (buku != null) {
            bukuDao.ubah(buku.denganStok(buku.stok() + 1));
        }
        LOG.info(() -> "Peminjaman " + peminjamanId + " selesai, denda " + denda);
        return denda;
    }

    public Peminjaman perpanjang(int peminjamanId, LocalDate tanggal)
            throws AturanPeminjamanException {
        Peminjaman p = peminjamanDao.cariId(peminjamanId);
        if (p == null) {
            throw new AturanPeminjamanException("Data peminjaman tidak ditemukan.");
        }
        if (p.sudahKembali()) {
            throw new AturanPeminjamanException(
                    "Buku sudah dikembalikan, tidak dapat diperpanjang.");
        }
        if (tanggal.isAfter(p.jatuhTempo())) {
            throw new AturanPeminjamanException(
                    "Peminjaman sudah terlambat, tidak dapat diperpanjang.");
        }
        if (ChronoUnit.DAYS.between(p.tanggalPinjam(), p.jatuhTempo()) > LAMA_PINJAM_HARI) {
            throw new AturanPeminjamanException(
                    "Peminjaman hanya boleh diperpanjang satu kali.");
        }
        Peminjaman baru = new Peminjaman(p.id(), p.anggotaId(), p.bukuId(), p.tanggalPinjam(),
                p.jatuhTempo().plusDays(LAMA_PINJAM_HARI), null, p.denda());
        peminjamanDao.ubah(baru);
        return baru;
    }

    public static long hitungDenda(LocalDate jatuhTempo, LocalDate tanggalKembali) {
        long hariTerlambat = ChronoUnit.DAYS.between(jatuhTempo, tanggalKembali);
        return Math.max(0, hariTerlambat) * DENDA_PER_HARI;
    }
}