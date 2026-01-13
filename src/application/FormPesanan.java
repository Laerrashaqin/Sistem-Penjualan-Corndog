package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class FormPesanan {

    public static void show() {
        Stage stage = new Stage();

        // ===== INPUT =====
        DatePicker dpTanggal = new DatePicker(LocalDate.now());

        ComboBox<String> cbProduk = new ComboBox<>();
        cbProduk.setPromptText("Pilih Produk");

        TextField tfJumlah = new TextField();
        tfJumlah.setPromptText("Jumlah");

        Label lblHarga = new Label("Harga: 0");
        Label lblTotal = new Label("Total: 0");

        Button btnHitung = new Button("HITUNG");
        Button btnSimpan = new Button("SIMPAN");

        final int[] harga = {0};
        final int[] total = {0};

        // ===== LOAD PRODUK =====
        try {
            Connection c = DBConnection.getConnection();
            ResultSet rs = c.createStatement()
                    .executeQuery("SELECT nama_produk FROM produk");
            while (rs.next()) {
                cbProduk.getItems().add(rs.getString("nama_produk"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ===== HITUNG TOTAL =====
        btnHitung.setOnAction(e -> {
            try {
                Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT harga FROM produk WHERE nama_produk=?");
                ps.setString(1, cbProduk.getValue());
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    harga[0] = rs.getInt("harga");
                    int jumlah = Integer.parseInt(tfJumlah.getText());
                    total[0] = harga[0] * jumlah;

                    lblHarga.setText("Harga: " + harga[0]);
                    lblTotal.setText("Total: " + total[0]);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ===== SIMPAN PESANAN =====
        btnSimpan.setOnAction(e -> {

            if (total[0] == 0) {
                new Alert(Alert.AlertType.WARNING,
                        "Klik HITUNG terlebih dahulu!").show();
                return;
            }

            try {
                Connection c = DBConnection.getConnection();

                // 1️⃣ INSERT pesanan
                PreparedStatement psPesanan = c.prepareStatement(
                        "INSERT INTO pesanan " +
                        "(tanggal_pesanan, waktu_pesenan, total_harga, status_pesanan, metode_pembayaran) " +
                        "VALUES (?,?,?,?,?)",
                        Statement.RETURN_GENERATED_KEYS
                );

                psPesanan.setDate(1, Date.valueOf(dpTanggal.getValue()));
                psPesanan.setTime(2, Time.valueOf(LocalTime.now()));
                psPesanan.setInt(3, total[0]);
                psPesanan.setString(4, "Diproses");
                psPesanan.setString(5, "Tunai");

                psPesanan.executeUpdate();

                ResultSet rsId = psPesanan.getGeneratedKeys();
                rsId.next();
                int idPesanan = rsId.getInt(1);

                // 2️⃣ Ambil id produk
                PreparedStatement psProduk = c.prepareStatement(
                        "SELECT id_produk FROM produk WHERE nama_produk=?");
                psProduk.setString(1, cbProduk.getValue());
                ResultSet rp = psProduk.executeQuery();
                rp.next();
                int idProduk = rp.getInt("id_produk");

                // 3️⃣ Insert detail_pesanan
                PreparedStatement psDetail = c.prepareStatement(
                        "INSERT INTO detail_pesanan " +
                        "(id_pesanan, id_produk, jumlah, harga_satuan, subtotal) " +
                        "VALUES (?,?,?,?,?)"
                );

                psDetail.setInt(1, idPesanan);
                psDetail.setInt(2, idProduk);
                psDetail.setInt(3, Integer.parseInt(tfJumlah.getText()));
                psDetail.setInt(4, harga[0]);
                psDetail.setInt(5, total[0]);

                psDetail.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION,
                        "Pesanan berhasil disimpan!").show();

                tfJumlah.clear();
                lblHarga.setText("Harga: 0");
                lblTotal.setText("Total: 0");
                total[0] = 0;

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ===== LAYOUT =====
        VBox root = new VBox(12,
                new Label("Tanggal Pesanan"), dpTanggal,
                new Label("Produk"), cbProduk,
                new Label("Jumlah"), tfJumlah,
                btnHitung, lblHarga, lblTotal,
                btnSimpan
        );
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 380, 480));
        stage.setTitle("Form Pesanan");
        stage.show();
    }
}