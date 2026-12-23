/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.EksporCsv;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
/**
 *
 * @author ASUS
 */
public class LaporanController {
    private final LaporanDao dao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;
        LocalDate hariIni = LocalDate.now();
        view.setRentang(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));
        view.getTampilkanButton().addActionListener(e -> segarkan());
        view.getEksporButton().addActionListener(e -> ekspor());
        view.getCetakButton().addActionListener(e -> cetak());
    }

    public void segarkan() {
        try {
            tampilkan();
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void tampilkan() {
        LocalDate dari;
        LocalDate sampai;
        try {
            dari = Format.parseTanggal(view.getDari());
            sampai = Format.parseTanggal(view.getSampai());
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan("Tanggal harus berformat dd/mm/yyyy.");
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanPeringatan("Tanggal awal tidak boleh setelah tanggal akhir.");
            return;
        }
        LocalDate hariIni = LocalDate.now();
        List<BarisLaporan> data = dao.peminjaman(dari, sampai, view.getStatus(), hariIni);
        view.tampilkanLaporan(data, dao.rekapBuku(dari, sampai), hariIni);
        long total = data.stream().mapToLong(BarisLaporan::denda).sum();
        view.tampilkanRingkasan(data.size() + " transaksi, total denda "
                + Format.rupiah(total));
    }

    private void ekspor() {
        String nama = view.getJudulLaporanAktif().toLowerCase().replace(' ', '_') + ".csv";
        Path file = view.pilihFileCsv(nama);
        if (file == null) {
            return;
        }
        try {
            EksporCsv.tulis(view.getModelAktif(), file);
            view.tampilkanInfo("Laporan disimpan ke " + file.getFileName() + ".");
        } catch (IOException e) {
            view.tampilkanKesalahan("Laporan gagal disimpan: " + e.getMessage());
        }
    }

    private void cetak() {
        String judul = "SiPerpus, " + view.getJudulLaporanAktif() + " "
                + view.getDari().trim() + " sampai " + view.getSampai().trim();
        try {
            if (!view.cetakTabelAktif(judul)) {
                view.tampilkanInfo("Pencetakan dibatalkan.");
            }
        } catch (PrinterException e) {
            view.tampilkanKesalahan("Laporan gagal dicetak: " + e.getMessage());
        }
    }
}