package com.praktikum.testing.repository;

import com.praktikum.testing.model.Buku;

import java.util.*;
import java.util.stream.Collectors;

public class MockRepositoryBuku {
    private final Map<String, Buku> storage = new HashMap<>();

    /**
     * Simpan buku baru atau overwrite jika isbn sudah ada
     * @param buku buku yang ingin disimpan
     * @return true jika berhasil, false jika input tidak valid
     */
    public boolean simpan(Buku buku) {
        if (buku == null) return false;
        if (buku.getIsbn() == null || buku.getIsbn().isEmpty()) return false;

        storage.put(buku.getIsbn(), buku);
        return true;
    }

    /**
     * Cari buku berdasarkan ISBN
     * @param isbn nomor ISBN buku
     * @return Optional buku
     */
    public Optional<Buku> cariByIsbn(String isbn) {
        if (isbn == null || isbn.isEmpty()) return Optional.empty();
        return Optional.ofNullable(storage.get(isbn));
    }

    /**
     * Cari buku berdasarkan judul (case insensitive, partial match)
     * @param judul kata kunci judul
     * @return list buku yang cocok
     */
    public List<Buku> cariByJudul(String judul) {
        if (judul == null || judul.trim().isEmpty()) return Collections.emptyList();

        String lowerJudul = judul.toLowerCase();
        return storage.values().stream()
                .filter(b -> b.getJudul() != null && b.getJudul().toLowerCase().contains(lowerJudul))
                .collect(Collectors.toList());
    }

    /**
     * Cari buku berdasarkan pengarang (exact match)
     * @param pengarang nama pengarang
     * @return list buku yang cocok
     */
    public List<Buku> cariByPengarang(String pengarang) {
        if (pengarang == null || pengarang.trim().isEmpty()) return Collections.emptyList();

        return storage.values().stream()
                .filter(b -> b.getPengarang() != null && b.getPengarang().equals(pengarang))
                .collect(Collectors.toList());
    }

    /**
     * Hapus buku berdasarkan ISBN
     * @param isbn nomor ISBN buku
     * @return true jika buku ditemukan dan dihapus, false jika tidak ditemukan atau isbn null
     */
    public boolean hapus(String isbn) {
        if (isbn == null) return false;
        return storage.remove(isbn) != null;
    }

    /**
     * Update jumlah tersedia buku
     * @param isbn nomor ISBN buku
     * @param jumlahTersedia jumlah tersedia baru
     * @return true jika berhasil update, false jika gagal validasi atau buku tidak ditemukan
     */
    public boolean updateJumlahTersedia(String isbn, int jumlahTersedia) {
        if (isbn == null || jumlahTersedia < 0) return false;
        Buku buku = storage.get(isbn);
        if (buku == null) return false;
        if (jumlahTersedia > buku.getJumlahTotal()) return false;

        buku.setJumlahTersedia(jumlahTersedia);
        return true;
    }

    /**
     * Mengembalikan semua buku di repository
     * @return list semua buku
     */
    public List<Buku> cariSemua() {
        return new ArrayList<>(storage.values());
    }

    /**
     * Menghapus semua buku di repository
     */
    public void bersihkan() {
        storage.clear();
    }

    /**
     * Mengembalikan jumlah buku di repository
     * @return jumlah buku
     */
    public int ukuran() {
        return storage.size();
    }

    /**
     * Mengecek apakah repository mengandung buku dengan ISBN tertentu
     * @param isbn nomor ISBN
     * @return true jika ada, false jika tidak ada
     */
    public boolean mengandung(String isbn) {
        if (isbn == null) return false;
        return storage.containsKey(isbn);
    }
}
