/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ASUS
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class AnggotaDaoJdbc implements AnggotaDao {
    private static final String SELECT = "SELECT id, npm, nama, prodi, email FROM anggota";

    public List<Anggota> semua() {
        return query(SELECT + " ORDER BY npm");
    }

    public List<Anggota> cari(String kata) {
        String pola = "%" + kata + "%";
        return query(SELECT + " WHERE npm LIKE ? OR nama LIKE ? ORDER BY npm", pola, pola);
    }

    public Anggota cariId(int id) {
        return satu(query(SELECT + " WHERE id = ?", id));
    }

    public Anggota cariNpm(String npm) {
        return satu(query(SELECT + " WHERE npm = ?", npm));
    }

    public Anggota tambah(Anggota a) {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection c = Database.buka();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isi(ps, a.npm(), a.nama(), a.prodi(), a.email());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return a.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal disimpan.", e);
        }
    }

    public void ubah(Anggota a) {
        jalankan("UPDATE anggota SET npm = ?, nama = ?, prodi = ?, email = ? WHERE id = ?",
                "Anggota gagal diubah.", a.npm(), a.nama(), a.prodi(), a.email(), a.id());
    }

    public void hapus(int id) {
        jalankan("DELETE FROM anggota WHERE id = ?",
                "Anggota gagal dihapus. Mungkin sudah memiliki riwayat peminjaman.", id);
    }

    private void jalankan(String sql, String pesan, Object... nilai) {
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            isi(ps, nilai);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException(pesan, e);
        }
    }

    private List<Anggota> query(String sql, Object... nilai) {
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            isi(ps, nilai);
            try (ResultSet rs = ps.executeQuery()) {
                List<Anggota> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new Anggota(rs.getInt("id"), rs.getString("npm"),
                            rs.getString("nama"), rs.getString("prodi"), rs.getString("email")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }

    private static Anggota satu(List<Anggota> daftar) {
        return daftar.isEmpty() ? null : daftar.get(0);
    }

    private static void isi(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }
}