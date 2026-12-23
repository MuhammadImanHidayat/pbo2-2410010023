/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
/**
 *
 * @author ASUS
 */
public final class Database {
    private static final Path FILE_KONFIGURASI = Path.of("config.properties");

    private Database() {
    }

    public static Connection buka() throws SQLException {
        Properties k = bacaKonfigurasi();
        return DriverManager.getConnection(k.getProperty("db.url"),
                k.getProperty("db.user"), k.getProperty("db.password", ""));
    }

    private static Properties bacaKonfigurasi() throws SQLException {
        if (!Files.exists(FILE_KONFIGURASI)) {
            throw new SQLException("File config.properties tidak ditemukan.");
        }
        Properties k = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE_KONFIGURASI)) {
            k.load(reader);
        } catch (IOException e) {
            throw new SQLException("Gagal membaca config.properties", e);
        }
        return k;
    }
}