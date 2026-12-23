/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author ASUS
 */
public class RekapBukuTableModel extends AbstractTableModel {
    private final String[] kolom = {"Kode", "Judul", "Jumlah Dipinjam", "Total Denda"};
    private List<RekapBuku> data = new ArrayList<>();

    public void setData(List<RekapBuku> baru) {
        data = baru;
        fireTableDataChanged();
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
        return k == 3 ? Long.class : Object.class;
    }

    @Override
    public Object getValueAt(int b, int k) {
        RekapBuku x = data.get(b);
        return switch (k) {
            case 0 -> x.kode();
            case 1 -> x.judul();
            case 2 -> x.jumlah();
            default -> x.totalDenda();
        };
    }
}