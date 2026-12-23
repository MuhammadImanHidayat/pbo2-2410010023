/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.sql.*;
import java.time.LocalDate;

/**
 *
 * @author ASUS
 */
public class PeminjamanDaoJdbc implements PeminjamanDao {

    public Peminjaman tambah(Peminjaman p) {
        String sql = "INSERT INTO peminjaman (anggota_id, buku_id, tanggal_pinjam, jatuh_tempo, "
                + "tanggal_kembali, denda) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = Database.buka();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.anggotaId());
            ps.setInt(2, p.bukuId());
            ps.setObject(3, p.tanggalPinjam());
            ps.setObject(4, p.jatuhTempo());
            ps.setObject(5, p.tanggalKembali());
            ps.setLong(6, p.denda());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return p.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Peminjaman gagal disimpan.", e);
        }
    }

    public Peminjaman cariId(int id) {
        String sql = "SELECT * FROM peminjaman WHERE id = ?";
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Peminjaman(rs.getInt("id"), rs.getInt("anggota_id"),
                        rs.getInt("buku_id"),
                        rs.getObject("tanggal_pinjam", LocalDate.class),
                        rs.getObject("jatuh_tempo", LocalDate.class),
                        rs.getObject("tanggal_kembali", LocalDate.class),
                        rs.getLong("denda"));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data peminjaman gagal dibaca.", e);
        }
    }

    public void ubah(Peminjaman p) {
        String sql = "UPDATE peminjaman SET tanggal_kembali = ?, denda = ? WHERE id = ?";
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setObject(1, p.tanggalKembali());
            ps.setLong(2, p.denda());
            ps.setInt(3, p.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Peminjaman gagal diperbarui.", e);
        }
    }

    public int jumlahAktif(int anggotaId) {
        String sql = "SELECT COUNT(*) FROM peminjaman WHERE anggota_id = ? "
                + "AND tanggal_kembali IS NULL";
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, anggotaId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Jumlah peminjaman gagal dihitung.", e);
        }
    }
}