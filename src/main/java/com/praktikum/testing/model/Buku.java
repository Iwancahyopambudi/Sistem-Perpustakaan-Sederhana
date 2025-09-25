package com.praktikum.testing.model;

import java.util.Objects;

public class Buku {
    private String isbn;
    private String judul;
    private String pengarang;
    private int jumlahTotal;
    private int jumlahTersedia;
    private double harga;

    public Buku(String isbn, String judul, String pengarang, int jumlahTotal, int jumlahTersedia, double harga) {
        this.isbn = isbn;
        this.judul = judul;
        this.pengarang = pengarang;
        this.jumlahTotal = jumlahTotal;
        this.jumlahTersedia = jumlahTersedia;
        this.harga = harga;
    }

    // Getter dan Setter
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }
    public String getPengarang() {
        return pengarang;
    }
    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }
    public int getJumlahTotal() {
        return jumlahTotal;
    }
    public void setJumlahTotal(int jumlahTotal) {
        this.jumlahTotal = jumlahTotal;
    }
    public int getJumlahTersedia() {
        return jumlahTersedia;
    }
    public void setJumlahTersedia(int jumlahTersedia) {
        this.jumlahTersedia = jumlahTersedia;
    }
    public double getHarga() {
        return harga;
    }
    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Override equals dan hashCode berdasarkan ISBN
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Buku)) return false;
        Buku buku = (Buku) o;
        return Objects.equals(getIsbn(), buku.getIsbn());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getIsbn());
    }
}
