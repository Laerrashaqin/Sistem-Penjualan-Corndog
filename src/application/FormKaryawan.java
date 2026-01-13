package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class FormKaryawan {

    public static void show() {
        Stage stage = new Stage();

        // JUDUL
        Label title = new Label("Input Data Karyawan");
        title.setStyle("-fx-font-size:20px; -fx-font-weight:bold; -fx-text-fill:#333;");

        // INPUT
        TextField tfNama = new TextField();
        tfNama.setPrefHeight(35);
        tfNama.setStyle("-fx-font-size:15px;");

        TextField tfPosisi = new TextField();
        tfPosisi.setPrefHeight(35);
        tfPosisi.setStyle("-fx-font-size:15px;");

        TextField tfTelp = new TextField();
        tfTelp.setPrefHeight(35);
        tfTelp.setStyle("-fx-font-size:15px;");

        DatePicker dpTanggal = new DatePicker(LocalDate.now());
        dpTanggal.setPrefHeight(35);
        dpTanggal.setStyle("-fx-font-size:15px;");

        // LABEL
        Label lblNama = new Label("Nama Karyawan");
        Label lblPosisi = new Label("Posisi");
        Label lblTelp = new Label("No Telepon");
        Label lblTanggal = new Label("Tanggal Masuk");

        lblNama.setStyle("-fx-font-size:15px; -fx-text-fill:#333;");
        lblPosisi.setStyle("-fx-font-size:15px; -fx-text-fill:#333;");
        lblTelp.setStyle("-fx-font-size:15px; -fx-text-fill:#333;");
        lblTanggal.setStyle("-fx-font-size:15px; -fx-text-fill:#333;");

        // BUTTON
        Button btnSimpan = new Button("SIMPAN");
        btnSimpan.setStyle(
                "-fx-background-color: linear-gradient(#f2f2f2, #dbdbdb 49%, #b5b5b5 50%, #919191);" +
                "-fx-effect: dropshadow(three-pass-box, rgba(192,192,192,0.8), 15, 0, 0, 0);" +
                "-fx-text-fill:#333333;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:5;"
        );

        // GRIDPANE
        GridPane grid = new GridPane();
        grid.setVgap(12);
        grid.setHgap(15);

        // FIX LEBAR KOLOM
        ColumnConstraints colLabel = new ColumnConstraints();
        colLabel.setMinWidth(150);
        colLabel.setPrefWidth(150);

        ColumnConstraints colInput = new ColumnConstraints();
        colInput.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(colLabel, colInput);

        // ADD KE GRID
        grid.add(lblNama, 0, 0);
        grid.add(tfNama, 1, 0);

        grid.add(lblPosisi, 0, 1);
        grid.add(tfPosisi, 1, 1);

        grid.add(lblTelp, 0, 2);
        grid.add(tfTelp, 1, 2);

        grid.add(lblTanggal, 0, 3);
        grid.add(dpTanggal, 1, 3);

        // ACTION SIMPAN
        btnSimpan.setOnAction(e -> {
            try {
                Connection conn = DBConnection.getConnection();
                String sql = "INSERT INTO karyawan VALUES (NULL,?,?,?,?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, tfNama.getText());
                ps.setString(2, tfPosisi.getText());
                ps.setString(3, tfTelp.getText());
                ps.setDate(4, java.sql.Date.valueOf(dpTanggal.getValue()));
                ps.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION, "Data karyawan berhasil disimpan").show();

                tfNama.clear();
                tfPosisi.clear();
                tfTelp.clear();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ROOT
        VBox root = new VBox(20, title, grid, btnSimpan);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color:#87CEFA;");

        stage.setScene(new Scene(root, 460, 420));
        stage.setTitle("Form Karyawan");
        stage.show();
    }
}
