package application;

import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import application.DBConnection;
import application.Produk;

import java.sql.*;

public class FormProduk {

    private static ObservableList<Produk> data =
            FXCollections.observableArrayList();

    public static void show() {
        Stage stage = new Stage();

        // ===== INPUT =====
        TextField tfNama = new TextField();
        TextField tfHarga = new TextField();
        TextField tfKategori = new TextField();

        Button btnSimpan = new Button("SIMPAN");

        GridPane form = new GridPane();
        form.setVgap(10);
        form.setHgap(10);

        form.add(new Label("Nama Produk"), 0, 0);
        form.add(tfNama, 1, 0);
        form.add(new Label("Harga"), 0, 1);
        form.add(tfHarga, 1, 1);
        form.add(new Label("Kategori"), 0, 2);
        form.add(tfKategori, 1, 2);

        // ===== TABLE =====
        TableView<Produk> table = new TableView<>();

        TableColumn<Produk, String> cNama =
                new TableColumn<>("Nama Produk");
        cNama.setCellValueFactory(
                new PropertyValueFactory<>("nama_produk"));
        cNama.setPrefWidth(200);

        TableColumn<Produk, Integer> cHarga =
                new TableColumn<>("Harga");
        cHarga.setCellValueFactory(
                new PropertyValueFactory<>("harga"));
        cHarga.setPrefWidth(100);

        TableColumn<Produk, String> cKategori =
                new TableColumn<>("Kategori");
        cKategori.setCellValueFactory(
                new PropertyValueFactory<>("kategori"));
        cKategori.setPrefWidth(150);

        table.getColumns().addAll(cNama, cHarga, cKategori);
        table.setItems(data);

        loadData();

        // ===== BUTTON ACTION =====
        btnSimpan.setOnAction(e -> {
            if (tfNama.getText().isEmpty()
                    || tfHarga.getText().isEmpty()
                    || tfKategori.getText().isEmpty()) {

                new Alert(Alert.AlertType.WARNING,
                        "Semua field wajib diisi").show();
                return;
            }

            try {
                int harga = Integer.parseInt(tfHarga.getText());

                Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO produk VALUES (NULL,?,?,?)");
                ps.setString(1, tfNama.getText());
                ps.setInt(2, harga);
                ps.setString(3, tfKategori.getText());
                ps.executeUpdate();

                loadData();

                tfNama.clear();
                tfHarga.clear();
                tfKategori.clear();

                new Alert(Alert.AlertType.INFORMATION,
                        "Produk berhasil ditambahkan").show();

            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR,
                        "Harga harus berupa angka").show();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(15, form, btnSimpan, table);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 600, 500));
        stage.setTitle("Data Produk");
        stage.show();
    }

    // ===== LOAD DATA =====
    private static void loadData() {
        data.clear();
        try {
            Connection c = DBConnection.getConnection();
            ResultSet rs = c.createStatement()
                    .executeQuery("SELECT * FROM produk");

            while (rs.next()) {
                data.add(new Produk(
                        rs.getInt("id_produk"),
                        rs.getString("nama_produk"),
                        rs.getInt("harga"),
                        rs.getString("kategori")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
