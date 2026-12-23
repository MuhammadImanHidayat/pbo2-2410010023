/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author ASUS
 */
public class AnggotaTableModel extends AbstractTableModel {
    private final String[] kolom = {"NPM", "Nama", "Prodi", "Email"};
    private List<Anggota> data = new ArrayList<>();

    public void setData(List<Anggota> baru) {
        data = baru;
        fireTableDataChanged();
    }

    public Anggota getBaris(int i) {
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
        Anggota a = data.get(b);
        return switch (k) {
            case 0 -> a.npm();
            case 1 -> a.nama();
            case 2 -> a.prodi();
            default -> a.email();
        };
    }
}