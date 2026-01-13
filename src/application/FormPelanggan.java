package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class FormPelanggan {

    public static void show() {
        Stage stage = new Stage();

        // JUDUL
        Label title = new Label("Input Data Pelanggan Ezzz.Cemilan");
        title.setStyle("-fx-font-size:20px; -fx-font-weight:bold; -fx-text-fill:#333;");

        // INPUT
        TextField tfNama = new TextField();
        tfNama.setStyle("-fx-font-size:15px;");
        tfNama.setPrefHeight(35);

        TextField tfTelp = new TextField();
        tfTelp.setStyle("-fx-font-size:15px;");
        tfTelp.setPrefHeight(35);

        TextArea taAlamat = new TextArea();
        taAlamat.setStyle("-fx-font-size:15px;");
        taAlamat.setPrefHeight(120);

        DatePicker dpTanggal = new DatePicker(LocalDate.now());
        dpTanggal.setStyle("-fx-font-size:15px;");
        dpTanggal.setPrefHeight(35);

        // LABEL
        Label lblNama = new Label("Nama Pelanggan");
        Label lblTelp = new Label("No Telepon");
        Label lblAlamat = new Label("Alamat");
        Label lblTanggal = new Label("Tanggal Daftar");

        lblNama.setStyle("-fx-font-size:14px; -fx-text-fill:#333;");
        lblTelp.setStyle("-fx-font-size:14px; -fx-text-fill:#333;");
        lblAlamat.setStyle("-fx-font-size:14px; -fx-text-fill:#333;");
        lblTanggal.setStyle("-fx-font-size:14px; -fx-text-fill:#333;");

        // BUTTON
        Button btnSimpan = new Button("SIMPAN");
        btnSimpan.setStyle(
        		"-fx-background-color: linear-gradient(#f2f2f2, #dbdbdb 49%, #b5b5b5 50%, #919191);" +
                	    "-fx-effect: dropshadow(three-pass-box, rgba(192, 192, 192, 0.8), 15, 0, 0, 0);" +
                	    "-fx-text-fill: #333333;" +
                	    "-fx-font-size: 15px;" +
                	    "-fx-font-weight: bold;" +
                	    "-fx-background-radius: 5;"
        );

        // GRID
        GridPane grid = new GridPane();
        grid.setVgap(12);
        grid.setHgap(15);

        // 🔥 FIX KOLOM
        ColumnConstraints colLabel = new ColumnConstraints();
        colLabel.setMinWidth(150);
        colLabel.setPrefWidth(150);

        ColumnConstraints colInput = new ColumnConstraints();
        colInput.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(colLabel, colInput);
     
        // Add ke grid
        grid.add(lblNama, 0, 0);
        grid.add(tfNama, 1, 0);

        grid.add(lblTelp, 0, 1);
        grid.add(tfTelp, 1, 1);

        grid.add(lblAlamat, 0, 2);
        grid.add(taAlamat, 1, 2);

        grid.add(lblTanggal, 0, 3);
        grid.add(dpTanggal, 1, 3);


        // ACTION
        btnSimpan.setOnAction(e -> {
            try {
                Connection conn = DBConnection.getConnection();
                String sql = "INSERT INTO pelanggan VALUES (NULL,?,?,?,?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, tfNama.getText());
                ps.setString(2, tfTelp.getText());
                ps.setString(3, taAlamat.getText()); // FIX
                ps.setDate(4, java.sql.Date.valueOf(dpTanggal.getValue()));
                ps.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION, "Data berhasil disimpan!").show();
                tfNama.clear();
                tfTelp.clear();
                taAlamat.clear();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ROOT
        VBox root = new VBox(20, title, grid, btnSimpan);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color:#89CFF0");

        stage.setScene(new Scene(root, 450, 480));
        stage.setTitle("Aplikasi Penjualan Corndog");
        stage.show();
    }
}