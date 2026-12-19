/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.List;

/**
 *
 * @author ASUS
 */
public interface BukuDao {

    List<Buku> semua();

    /** Mengembalikan null jika tidak ditemukan. */
    Buku cariId(int id);

    /** Menyimpan buku baru dan mengembalikan buku dengan id yang sudah terisi. */
    Buku tambah(Buku buku);

    void ubah(Buku buku);

    void hapus(int id);
}