package application;

public class Laporan {

    private String namaProduk;
    private int jumlah;
    private int totalHarga;

    public Laporan(String namaProduk, int jumlah, int totalHarga) {
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getTotalHarga() {
        return totalHarga;
    }
}