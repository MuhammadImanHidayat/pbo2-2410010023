/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.*;
import id.ac.uniska.pbo2.siperpus.dao.*;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.*;
import id.ac.uniska.pbo2.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.siperpus.view.*;
import javax.swing.SwingUtilities;
/**
 *
 * @author ASUS
 */
public class AplikasiSiPerpus {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            BukuDao bukuDao = new BukuDaoJdbc();
            AnggotaDao anggotaDao = new AnggotaDaoJdbc();
            PeminjamanDao peminjamanDao = new PeminjamanDaoJdbc();
            LaporanDao laporanDao = new LaporanDaoJdbc();
            PeminjamanService service =
                    new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

            PanelBuku panelBuku = new PanelBuku();
            PanelAnggota panelAnggota = new PanelAnggota();
            PanelPeminjaman panelPeminjaman = new PanelPeminjaman();
            PanelLaporan panelLaporan = new PanelLaporan();
            LaporanController laporan = new LaporanController(laporanDao, panelLaporan);
            
            BukuController buku = new BukuController(bukuDao, panelBuku);
            AnggotaController anggota = new AnggotaController(anggotaDao, panelAnggota);
            PeminjamanController peminjaman = new PeminjamanController(service,
                    anggotaDao, bukuDao, laporanDao, panelPeminjaman);

            JendelaUtama jendela = new JendelaUtama("SiPerpus");
            jendela.tambahHalaman("Buku", panelBuku, buku::segarkan);
            jendela.tambahHalaman("Anggota", panelAnggota, anggota::segarkan);
            jendela.tambahHalaman("Peminjaman", panelPeminjaman, peminjaman::segarkan);
            jendela.tambahHalaman("Laporan", panelLaporan, laporan::segarkan);
            jendela.setVisible(true);
        });
    }
}
