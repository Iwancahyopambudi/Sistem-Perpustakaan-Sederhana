package com.praktikum.testing.util;

import com.praktikum.testing.model.Anggota;
import com.praktikum.testing.model.Buku;
import com.praktikum.testing.util.ValidationUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilsTest {

    @DisplayName("Email valid harus mengembalikan true")
    @Test
    void testEmailValid() {
        assertTrue(ValidationUtils.isValidEmail("mahasiswa@univ.ac.id"));
        assertTrue(ValidationUtils.isValidEmail("test@gmail.com"));
        assertTrue(ValidationUtils.isValidEmail("user123@domain.org"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "email-tanpa-at.com", "email@", "@domain.com", "email@.com", "email@domain.", "mahasiswa@univ..id"})
    @DisplayName("Email tidak valid harus mengembalikan false")
    void testEmailTidakValid(String emailTidakValid) {
        assertFalse(ValidationUtils.isValidEmail(emailTidakValid));
    }

    @DisplayName("Email null harus mengembalikan false")
    @Test
    void testEmailNull() {
        assertFalse(ValidationUtils.isValidEmail(null));
    }

    @DisplayName("Nomor telepon valid harus mengembalikan true")
    @Test
    void testNomorTeleponValid() {
        assertTrue(ValidationUtils.isValidNomorTelepon("081234567890"));
        assertTrue(ValidationUtils.isValidNomorTelepon("+6281234567890"));
        assertTrue(ValidationUtils.isValidNomorTelepon("0812-3456-7890"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "123456789", "07123456789", "081234", "+6271234567"})
    @DisplayName("Nomor telepon tidak valid harus mengembalikan false")
    void testNomorTeleponTidakValid(String teleponTidakValid) {
        assertFalse(ValidationUtils.isValidNomorTelepon(teleponTidakValid));
    }

    @DisplayName("ISBN valid harus mengembalikan true")
    @Test
    void testISBNValid() {
        assertTrue(ValidationUtils.isValidISBN("1234567890"));
        assertTrue(ValidationUtils.isValidISBN("1234567890123"));
        assertTrue(ValidationUtils.isValidISBN("123-456-7890-123"));
    }

    @DisplayName("Buku valid harus mengembalikan true")
    @Test
    void testBukuValid() {
        Buku buku = new Buku("1234567890", "Pemrograman Java", "John Doe", "Publisher", 5, 5, 150000.0);
        assertTrue(ValidationUtils.isValidBuku(buku));
    }

    @DisplayName("Buku dengan data tidak valid harus mengembalikan false")
    @Test
    void testBukuTidakValid() {
        assertFalse(ValidationUtils.isValidBuku(null));
        Buku bukuIsbnTidakValid = new Buku("123", "Judul", "Pengarang", "Penerbit", 5, 5, 100000.0);
        assertFalse(ValidationUtils.isValidBuku(bukuIsbnTidakValid));

        Buku bukuJumlahNegatif = new Buku("1234567890", "Judul", "Pengarang", "Penerbit", -1, 5, 100000.0);
        assertFalse(ValidationUtils.isValidBuku(bukuJumlahNegatif));

        Buku bukuHargaNegatif = new Buku("1234567890", "Judul", "Pengarang", "Penerbit", 5, 5, -100000.0);
        assertFalse(ValidationUtils.isValidBuku(bukuHargaNegatif));
    }

    @DisplayName("Anggota valid harus mengembalikan true")
    @Test
    void testAnggotaValid() {
        Anggota anggota = new Anggota("A001", "John Doe", "john@univ.ac.id", "081234567890", Anggota.TipeAnggota.MAHASISWA);
        assertTrue(ValidationUtils.isValidAnggota(anggota));
    }

    @DisplayName("String valid harus mengembalikan true")
    @Test
    void testStringValid() {
        assertTrue(ValidationUtils.isValidString("teks"));
        assertTrue(ValidationUtils.isValidString("Teks dengan spasi"));
        assertFalse(ValidationUtils.isValidString(""));
        assertFalse(ValidationUtils.isValidString(" "));
        assertFalse(ValidationUtils.isValidString(null));
    }

    @DisplayName("Angka positif dan non-negatif harus valid")
    @Test
    void testValidasiAngka() {
        assertTrue(ValidationUtils.isAngkaPositif(100.0));
        assertFalse(ValidationUtils.isAngkaPositif(0.0));
        assertFalse(ValidationUtils.isAngkaPositif(-1.0));

        assertTrue(ValidationUtils.isAngkaNonNegatif(100.0));
        assertTrue(ValidationUtils.isAngkaNonNegatif(0.0));
        assertFalse(ValidationUtils.isAngkaNonNegatif(-1.0));
    }
}
