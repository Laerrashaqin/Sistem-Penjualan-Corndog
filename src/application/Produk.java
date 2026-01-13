package application;

public class Produk {
    private int id_produk;
    private String nama_produk;
    private int harga;
    private String kategori;

    public Produk(int id, String nama, int harga, String kategori) {
        this.id_produk = id;
        this.nama_produk = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public int getId_produk() { return id_produk; }
    public String getNama_produk() { return nama_produk; }
    public int getHarga() { return harga; }
    public String getKategori() { return kategori; }
}