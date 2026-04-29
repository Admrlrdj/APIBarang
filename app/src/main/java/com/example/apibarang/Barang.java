package com.example.apibarang;

public class Barang {
    private String _id; // MongoDB otomatis pakai _id
    private String nama_barang;
    private int harga;
    private int stok;
    private String deskripsi;

    // Buat Getter dan Setter (Alt + Insert di Android Studio)
    public String getNamaBarang() { return nama_barang; }
    public int getHarga() { return harga; }
    public int getStok() { return stok; }
}