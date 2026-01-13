package application;

import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;
import java.time.LocalDate;

public class LaporanPenjualan {

    private static TableView<Laporan> table = new TableView<>();
    private static ObservableList<Laporan> data =
            FXCollections.observableArrayList();
    private static Label lblTotal = new Label("Total Pendapatan: Rp 0");

    public static void show() {
        Stage stage = new Stage();

        DatePicker datePicker = new DatePicker(LocalDate.now());

        // ====== TABLE COLUMN ======
        TableColumn<Laporan, String> colProduk =
                new TableColumn<>("Nama Produk");
        colProduk.setCellValueFactory(
                new PropertyValueFactory<>("namaProduk"));

        TableColumn<Laporan, Integer> colJumlah =
                new TableColumn<>("Jumlah Terjual");
        colJumlah.setCellValueFactory(
                new PropertyValueFactory<>("jumlah"));

        TableColumn<Laporan, Integer> colHarga =
                new TableColumn<>("Total Harga");
        colHarga.setCellValueFactory(
                new PropertyValueFactory<>("totalHarga"));

        table.getColumns().addAll(colProduk, colJumlah, colHarga);
        table.setItems(data);

        // LOAD DATA AWAL (HARI INI)
        loadData(LocalDate.now());

        // EVENT DATEPICKER
        datePicker.setOnAction(e ->
                loadData(datePicker.getValue()));

        VBox root = new VBox(12,
                new Label("Pilih Tanggal Laporan"),
                datePicker,
                table,
                lblTotal
        );
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 600, 420));
        stage.setTitle("Laporan Penjualan Harian");
        stage.show();
    }

    // ================= LOAD DATA =================
    private static void loadData(LocalDate tanggal) {
        data.clear();
        int totalPendapatan = 0;

        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "SELECT pr.nama_produk, " +
                "SUM(dp.jumlah) AS total_terjual, " +
                "SUM(dp.subtotal) AS total_harga " +
                "FROM detail_pesanan dp " +
                "JOIN produk pr ON dp.id_produk = pr.id_produk " +
                "JOIN pesanan p ON dp.id_pesanan = p.id_pesanan " +
                "WHERE p.tanggal_pesanan = ? " +
                "GROUP BY pr.nama_produk"
            );

            ps.setDate(1, Date.valueOf(tanggal));
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                data.add(new Laporan(
                        rs.getString("nama_produk"),
                        rs.getInt("total_terjual"),
                        rs.getInt("total_harga")
                ));
                totalPendapatan += rs.getInt("total_harga");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        lblTotal.setText("Total Pendapatan: Rp " + totalPendapatan);
    }
}