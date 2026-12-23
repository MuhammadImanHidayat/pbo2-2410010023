/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;
/**
 *
 * @author ASUS
 */
class FormatTest {
    @Test
    void tanggalDiformatHariBulanTahun() {
        assertEquals("01/12/2026", Format.tanggal(LocalDate.of(2026, 12, 1)));
        assertEquals("", Format.tanggal(null));
    }

    @Test
    void tanggalYangTidakAdaDitolak() {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("31/02/2026"));
    }

    @Test
    void rupiahMemakaiPemisahRibuan() {
        assertEquals("Rp125.000", Format.rupiah(125000));
    }
}