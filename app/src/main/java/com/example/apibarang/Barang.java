package com.example.apibarang;

public class Barang {
    private String _id;
    private String nama_barang;
    private String kategori;
    private int stok;
    private double harga;

    public Barang(String nama_barang, String kategori, int stok, double harga) {
        this.nama_barang = nama_barang;
        this.kategori = kategori;
        this.stok = stok;
        this.harga = harga;
    }

    public String getId() { return _id; }
    public String getNamaBarang() { return nama_barang; }
    public String getKategori() { return kategori; }
    public int getStok() { return stok; }
    public double getHarga() { return harga; }
}