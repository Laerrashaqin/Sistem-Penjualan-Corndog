package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {

        // ================= MENU BAR =================
        MenuBar menuBar = new MenuBar();

        // ===== MENU DATA =====
        Menu menuData = new Menu("Data");

        MenuItem pelangganMenu = new MenuItem("Pelanggan");
        MenuItem karyawanMenu = new MenuItem("Karyawan");
        MenuItem produkMenu = new MenuItem("Produk");
        MenuItem pesananMenu = new MenuItem("Pesanan");

        menuData.getItems().addAll(
                pelangganMenu,
                karyawanMenu,
                produkMenu,
                pesananMenu
        );

        // ===== MENU LAPORAN =====
        Menu menuLaporan = new Menu("Laporan");
        MenuItem laporanPenjualan = new MenuItem("Laporan Penjualan");
        menuLaporan.getItems().add(laporanPenjualan);

        menuBar.getMenus().addAll(menuData, menuLaporan);

        // ================= ROOT =================
        VBox root = new VBox(menuBar);

        // ===== BACKGROUND IMAGE =====
        Image bgImage = new Image(
                getClass().getResourceAsStream("/application/img/Ezzz.cemilan.jfif")
        );

        BackgroundImage backgroundImage = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(
                        BackgroundSize.AUTO,
                        BackgroundSize.AUTO,
                        false,
                        false,
                        true,
                        false
                )
        );
        root.setBackground(new Background(backgroundImage));

        // ================= EVENT HANDLER =================
        pelangganMenu.setOnAction(e -> FormPelanggan.show());
        karyawanMenu.setOnAction(e -> FormKaryawan.show());
        produkMenu.setOnAction(e -> FormProduk.show());
        pesananMenu.setOnAction(e -> FormPesanan.show());
        laporanPenjualan.setOnAction(e -> LaporanPenjualan.show());

        // ================= SCENE =================
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setTitle("Ezzz.Cemilan | Sistem Penjualan Corndog");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}