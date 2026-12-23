/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class BukuController {
    private final BukuDao dao;
    private final PanelBuku view;

    public BukuController(BukuDao dao, PanelBuku view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));
        view.getCariButton().addActionListener(e -> jalankan(this::muatData));
        view.getCariField().addActionListener(e -> jalankan(this::muatData));
        jalankan(this::muatData);
    }

    public void segarkan() {
        jalankan(this::muatData);
    }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? ""
                    : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    public void muatData() {
        String kata = view.getKataKunci();
        view.tampilkanData(kata.isEmpty() ? dao.semua() : dao.cari(kata));
    }

    private void tambah() {
        Buku isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Buku", isian);
            if (isian == null) {
                return;
            }
            if (dao.cariKode(isian.kode()) == null) {
                break;
            }
            view.tampilkanKesalahan("Kode " + isian.kode() + " sudah dipakai buku lain.");
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo("Buku \"" + isian.judul() + "\" berhasil ditambahkan.");
    }

    private void ubah() {
        Buku lama = view.getBukuTerpilih();
        if (lama == null) {
            return;
        }
        Buku isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Buku", isian);
            if (isian == null) {
                return;
            }
            Buku pemilik = dao.cariKode(isian.kode());
            if (pemilik == null || pemilik.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan("Kode " + isian.kode() + " sudah dipakai buku lain.");
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo("Buku \"" + isian.judul() + "\" berhasil diubah.");
    }

    private void hapus() {
        Buku buku = view.getBukuTerpilih();
        if (buku == null) {
            return;
        }
        if (view.konfirmasi("Hapus buku \"" + buku.judul() + "\"?")) {
            dao.hapus(buku.id());
            muatData();
            view.tampilkanInfo("Buku \"" + buku.judul() + "\" berhasil dihapus.");
        }
    }
}