/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class PeminjamanDaoMemori implements PeminjamanDao {
    private final List<Peminjaman> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public Peminjaman tambah(Peminjaman peminjaman) {
        Peminjaman baru = peminjaman.denganId(++idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public Peminjaman cariId(int id) {
        return daftar.stream().filter(p -> p.id() == id).findFirst().orElse(null);
    }

    @Override
    public void ubah(Peminjaman peminjaman) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == peminjaman.id()) {
                daftar.set(i, peminjaman);
                return;
            }
        }
    }

    @Override
    public int jumlahAktif(int anggotaId) {
        return (int) daftar.stream()
                .filter(p -> p.anggotaId() == anggotaId && !p.sudahKembali())
                .count();
    }
}