/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
/**
 *
 * @author ASUS
 */
public class PenampilPilihan extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index,
            boolean dipilih, boolean fokus) {
        super.getListCellRendererComponent(list, value, index, dipilih, fokus);
        if (value instanceof Anggota a) {
            setText(a.npm() + "  " + a.nama());
        } else if (value instanceof Buku b) {
            setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
        }
        return this;
    }
}