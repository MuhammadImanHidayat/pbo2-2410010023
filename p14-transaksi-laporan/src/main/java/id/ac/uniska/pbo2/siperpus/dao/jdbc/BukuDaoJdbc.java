/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ASUS
 */
public class BukuDaoJdbc implements BukuDao {
    private static final String SELECT =
            "SELECT id, kode, judul, penulis, tahun, stok FROM buku";

    public List<Buku> semua() {
        return query(SELECT + " ORDER BY kode");
    }

    public List<Buku> cari(String kata) {
        String pola = "%" + kata + "%";
        return query(SELECT + " WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ? ORDER BY kode",
                pola, pola, pola);
    }

    public Buku cariId(int id) {
        return satu(query(SELECT + " WHERE id = ?", id));
    }

    public Buku cariKode(String kode) {
        return satu(query(SELECT + " WHERE kode = ?", kode));
    }

    public Buku tambah(Buku b) {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Database.buka();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isi(ps, b.kode(), b.judul(), b.penulis(), b.tahun(), b.stok());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return b.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Buku gagal disimpan.", e);
        }
    }

    public void ubah(Buku b) {
        jalankan("UPDATE buku SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ? WHERE id = ?",
                "Buku gagal diubah.",
                b.kode(), b.judul(), b.penulis(), b.tahun(), b.stok(), b.id());
    }

    public void hapus(int id) {
        jalankan("DELETE FROM buku WHERE id = ?",
                "Buku gagal dihapus. Mungkin sudah memiliki riwayat peminjaman.", id);
    }

    private void jalankan(String sql, String pesan, Object... nilai) {
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            isi(ps, nilai);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException(pesan, e);
        }
    }

    private List<Buku> query(String sql, Object... nilai) {
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            isi(ps, nilai);
            try (ResultSet rs = ps.executeQuery()) {
                List<Buku> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new Buku(rs.getInt("id"), rs.getString("kode"),
                            rs.getString("judul"), rs.getString("penulis"),
                            rs.getInt("tahun"), rs.getInt("stok")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal dibaca.", e);
        }
    }

    private static Buku satu(List<Buku> daftar) {
        return daftar.isEmpty() ? null : daftar.get(0);
    }

    private static void isi(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }
}