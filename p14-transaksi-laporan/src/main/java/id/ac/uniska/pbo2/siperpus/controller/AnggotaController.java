/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.view.PanelAnggota;
/**
 *
 * @author ASUS
 */
public class AnggotaController {
    private final AnggotaDao dao;
    private final PanelAnggota view;

    public AnggotaController(AnggotaDao dao, PanelAnggota view) {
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

    private void muatData() {
        String kata = view.getKataKunci();
        view.tampilkanData(kata.isEmpty() ? dao.semua() : dao.cari(kata));
    }

    private void tambah() {
        Anggota isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Anggota", isian);
            if (isian == null) {
                return;
            }
            if (dao.cariNpm(isian.npm()) == null) {
                break;
            }
            view.tampilkanKesalahan("NPM " + isian.npm() + " sudah dipakai.");
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo(isian.nama() + " berhasil ditambahkan.");
    }

    private void ubah() {
        Anggota lama = view.getAnggotaTerpilih();
        if (lama == null) {
            return;
        }
        Anggota isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Anggota", isian);
            if (isian == null) {
                return;
            }
            Anggota pemilik = dao.cariNpm(isian.npm());
            if (pemilik == null || pemilik.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan("NPM " + isian.npm() + " sudah dipakai.");
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo(isian.nama() + " berhasil diubah.");
    }

    private void hapus() {
        Anggota a = view.getAnggotaTerpilih();
        if (a != null && view.konfirmasi("Hapus anggota " + a.nama() + "?")) {
            dao.hapus(a.id());
            muatData();
            view.tampilkanInfo(a.nama() + " berhasil dihapus.");
        }
    }
}