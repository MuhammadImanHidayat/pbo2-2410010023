/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

import java.time.LocalDate;
/**
 *
 * @author ASUS
 */
public record BarisLaporan(int idPeminjaman, String npm, String namaAnggota, String kodeBuku,
        String judulBuku, LocalDate tanggalPinjam, LocalDate jatuhTempo,
        LocalDate tanggalKembali, long denda) {

    public String status(LocalDate acuan) {
        if (tanggalKembali != null) {
            return "Kembali";
        }
        return jatuhTempo.isBefore(acuan) ? "Terlambat" : "Dipinjam";
    }
}