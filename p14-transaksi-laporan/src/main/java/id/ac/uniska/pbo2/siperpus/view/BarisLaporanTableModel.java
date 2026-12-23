/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author ASUS
 */
public class BarisLaporanTableModel extends AbstractTableModel {
    private final String[] kolom = {"No", "NPM", "Nama", "Kode", "Judul",
        "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"};
    private List<BarisLaporan> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> baru, LocalDate tanggalAcuan) {
        data = baru;
        acuan = tanggalAcuan;
        fireTableDataChanged();
    }

    public BarisLaporan getBaris(int i) {
        return data.get(i);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int k) {
        return kolom[k];
    }

    @Override
    public Class<?> getColumnClass(int k) {
        return k == 8 ? Long.class : Object.class;
    }

    @Override
    public Object getValueAt(int b, int k) {
        BarisLaporan x = data.get(b);
        return switch (k) {
            case 0 -> x.idPeminjaman();
            case 1 -> x.npm();
            case 2 -> x.namaAnggota();
            case 3 -> x.kodeBuku();
            case 4 -> x.judulBuku();
            case 5 -> Format.tanggal(x.tanggalPinjam());
            case 6 -> Format.tanggal(x.jatuhTempo());
            case 7 -> Format.tanggal(x.tanggalKembali());
            case 8 -> x.denda();
            default -> x.status(acuan);
        };
    }
}