/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author ASUS
 */
public class BukuTableModel extends AbstractTableModel {
    private final String[] kolom = {"Kode", "Judul", "Penulis", "Tahun", "Stok"};
    private List<Buku> data = new ArrayList<>();

    public void setData(List<Buku> baru) {
        data = baru;
        fireTableDataChanged();
    }

    public Buku getBaris(int i) {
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
    public Object getValueAt(int b, int k) {
        Buku x = data.get(b);
        return switch (k) {
            case 0 -> x.kode();
            case 1 -> x.judul();
            case 2 -> x.penulis();
            case 3 -> x.tahun();
            default -> x.stok();
        };
    }
}