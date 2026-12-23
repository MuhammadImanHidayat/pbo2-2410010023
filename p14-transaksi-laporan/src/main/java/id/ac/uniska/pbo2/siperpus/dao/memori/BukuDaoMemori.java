/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class BukuDaoMemori implements BukuDao {
    private final List<Buku> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Buku> semua() {
        return daftar.stream().sorted(Comparator.comparing(Buku::kode)).toList();
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        return semua().stream()
                .filter(b -> b.kode().toLowerCase().contains(kata)
                        || b.judul().toLowerCase().contains(kata)
                        || b.penulis().toLowerCase().contains(kata))
                .toList();
    }

    @Override
    public Buku cariId(int id) {
        return daftar.stream().filter(b -> b.id() == id).findFirst().orElse(null);
    }

    @Override
    public Buku cariKode(String kode) {
        return daftar.stream().filter(b -> b.kode().equalsIgnoreCase(kode))
                .findFirst().orElse(null);
    }

    @Override
    public Buku tambah(Buku buku) {
        Buku baru = buku.denganId(++idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Buku buku) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == buku.id()) {
                daftar.set(i, buku);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(b -> b.id() == id);
    }
}