/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.List;
/**
 *
 * @author ASUS
 */
public interface AnggotaDao {
    List<Anggota> semua();
    List<Anggota> cari(String kataKunci);
    Anggota cariId(int id);
    Anggota cariNpm(String npm);
    Anggota tambah(Anggota anggota);
    void ubah(Anggota anggota);
    void hapus(int id);
}