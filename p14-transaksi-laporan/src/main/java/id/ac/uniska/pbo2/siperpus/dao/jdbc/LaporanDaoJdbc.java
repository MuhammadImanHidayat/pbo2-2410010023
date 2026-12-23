/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ASUS
 */
public class LaporanDaoJdbc implements LaporanDao {
    private static final String SELECT_PEMINJAMAN = """
            SELECT p.id, a.npm, a.nama, b.kode, b.judul,
                   p.tanggal_pinjam, p.jatuh_tempo, p.tanggal_kembali, p.denda
            FROM peminjaman p
            JOIN anggota a ON a.id = p.anggota_id
            JOIN buku b ON b.id = p.buku_id
            """;

    public List<BarisLaporan> peminjamanAktif() {
        return query(SELECT_PEMINJAMAN
                + "WHERE p.tanggal_kembali IS NULL ORDER BY p.jatuh_tempo, p.id", List.of());
    }

    public List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan) {
        StringBuilder sql = new StringBuilder(SELECT_PEMINJAMAN)
                .append("WHERE p.tanggal_pinjam BETWEEN ? AND ?");
        List<Object> parameter = new ArrayList<>(List.of(dari, sampai));
        switch (status) {
            case BELUM_KEMBALI -> sql.append(" AND p.tanggal_kembali IS NULL");
            case TERLAMBAT -> {
                sql.append(" AND p.tanggal_kembali IS NULL AND p.jatuh_tempo < ?");
                parameter.add(acuan);
            }
            case SUDAH_KEMBALI -> sql.append(" AND p.tanggal_kembali IS NOT NULL");
            default -> {
            }
        }
        sql.append(" ORDER BY p.tanggal_pinjam, p.id");
        return query(sql.toString(), parameter);
    }

    public List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai) {
        String sql = """
                SELECT b.kode, b.judul, COUNT(p.id) AS jumlah, SUM(p.denda) AS total_denda
                FROM peminjaman p
                JOIN buku b ON b.id = p.buku_id
                WHERE p.tanggal_pinjam BETWEEN ? AND ?
                GROUP BY b.id, b.kode, b.judul
                ORDER BY jumlah DESC, b.kode
                """;
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setObject(1, dari);
            ps.setObject(2, sampai);
            try (ResultSet rs = ps.executeQuery()) {
                List<RekapBuku> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new RekapBuku(rs.getString("kode"), rs.getString("judul"),
                            rs.getInt("jumlah"), rs.getLong("total_denda")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Rekap buku gagal dibaca.", e);
        }
    }

    private List<BarisLaporan> query(String sql, List<Object> parameter) {
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < parameter.size(); i++) {
                ps.setObject(i + 1, parameter.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<BarisLaporan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new BarisLaporan(rs.getInt("id"), rs.getString("npm"),
                            rs.getString("nama"), rs.getString("kode"), rs.getString("judul"),
                            rs.getObject("tanggal_pinjam", LocalDate.class),
                            rs.getObject("jatuh_tempo", LocalDate.class),
                            rs.getObject("tanggal_kembali", LocalDate.class),
                            rs.getLong("denda")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Laporan peminjaman gagal dibaca.", e);
        }
    }
}