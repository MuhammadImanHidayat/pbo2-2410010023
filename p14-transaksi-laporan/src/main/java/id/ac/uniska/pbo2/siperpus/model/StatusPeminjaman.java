/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

/**
 *
 * @author ASUS
 */
public enum StatusPeminjaman {
    SEMUA("Semua status"),
    BELUM_KEMBALI("Belum kembali"),
    TERLAMBAT("Terlambat"),
    SUDAH_KEMBALI("Sudah kembali");

    private final String label;

    StatusPeminjaman(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}