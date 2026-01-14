-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Server version:               8.4.3 - MySQL Community Server - GPL
-- Server OS:                    Win64
-- HeidiSQL Version:             12.8.0.6908
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Dumping database structure for ezzz_cemilan
DROP DATABASE IF EXISTS `ezzz_cemilan`;
CREATE DATABASE IF NOT EXISTS `ezzz_cemilan` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `ezzz_cemilan`;

-- Dumping structure for table ezzz_cemilan.detail_pesanan
DROP TABLE IF EXISTS `detail_pesanan`;
CREATE TABLE IF NOT EXISTS `detail_pesanan` (
  `id_detail` int NOT NULL AUTO_INCREMENT,
  `id_pesanan` int DEFAULT NULL,
  `id_produk` int DEFAULT NULL,
  `jumlah` int DEFAULT NULL,
  `harga_satuan` int DEFAULT NULL,
  `subtotal` int DEFAULT NULL,
  `catatan_khusus` text,
  PRIMARY KEY (`id_detail`),
  KEY `id_pesanan` (`id_pesanan`),
  KEY `id_produk` (`id_produk`),
  CONSTRAINT `detail_pesanan_ibfk_1` FOREIGN KEY (`id_pesanan`) REFERENCES `pesanan` (`id_pesanan`),
  CONSTRAINT `detail_pesanan_ibfk_2` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table ezzz_cemilan.detail_pesanan: ~0 rows (approximately)
INSERT INTO `detail_pesanan` (`id_detail`, `id_pesanan`, `id_produk`, `jumlah`, `harga_satuan`, `subtotal`, `catatan_khusus`) VALUES
	(1, 4, 1, 5, 10000, 50000, NULL),
	(2, 5, 2, 4, 6000, 24000, NULL),
	(3, 6, 3, 6, 8000, 48000, NULL),
	(4, 7, 1, 7, 10000, 70000, NULL),
	(5, 8, 3, 10, 8000, 80000, NULL);

-- Dumping structure for table ezzz_cemilan.karyawan
DROP TABLE IF EXISTS `karyawan`;
CREATE TABLE IF NOT EXISTS `karyawan` (
  `id_karyawan` int NOT NULL AUTO_INCREMENT,
  `nama_karyawan` varchar(100) DEFAULT NULL,
  `posisi` varchar(50) DEFAULT NULL,
  `no_telepon` varchar(20) DEFAULT NULL,
  `tanggal_masuk` date DEFAULT NULL,
  PRIMARY KEY (`id_karyawan`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table ezzz_cemilan.karyawan: ~1 rows (approximately)
INSERT INTO `karyawan` (`id_karyawan`, `nama_karyawan`, `posisi`, `no_telepon`, `tanggal_masuk`) VALUES
	(1, 'rara', 'kasir', '0878954', '2026-01-13'),
	(2, 'zulfa ', 'admin', '083877666654', '2026-01-13');

-- Dumping structure for table ezzz_cemilan.pelanggan
DROP TABLE IF EXISTS `pelanggan`;
CREATE TABLE IF NOT EXISTS `pelanggan` (
  `id_pelanggan` int NOT NULL AUTO_INCREMENT,
  `nama_pelanggan` varchar(100) DEFAULT NULL,
  `no_telepon` varchar(20) DEFAULT NULL,
  `alamat` text,
  `tanggal_daftar` date DEFAULT NULL,
  PRIMARY KEY (`id_pelanggan`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table ezzz_cemilan.pelanggan: ~0 rows (approximately)
INSERT INTO `pelanggan` (`id_pelanggan`, `nama_pelanggan`, `no_telepon`, `alamat`, `tanggal_daftar`) VALUES
	(1, '', '', '', '2026-01-10'),
	(2, 'susi', '', '', '2026-01-13');

-- Dumping structure for table ezzz_cemilan.pesanan
DROP TABLE IF EXISTS `pesanan`;
CREATE TABLE IF NOT EXISTS `pesanan` (
  `id_pesanan` int NOT NULL AUTO_INCREMENT,
  `id_pelanggan` int DEFAULT NULL,
  `id_karyawan` int DEFAULT NULL,
  `tanggal_pesanan` date DEFAULT NULL,
  `waktu_pesenan` time DEFAULT NULL,
  `total_harga` int DEFAULT NULL,
  `status_pesanan` varchar(50) DEFAULT NULL,
  `metode_pembayaran` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id_pesanan`),
  KEY `id_pelanggan` (`id_pelanggan`),
  KEY `id_karyawan` (`id_karyawan`),
  CONSTRAINT `pesanan_ibfk_1` FOREIGN KEY (`id_pelanggan`) REFERENCES `pelanggan` (`id_pelanggan`),
  CONSTRAINT `pesanan_ibfk_2` FOREIGN KEY (`id_karyawan`) REFERENCES `karyawan` (`id_karyawan`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table ezzz_cemilan.pesanan: ~0 rows (approximately)
INSERT INTO `pesanan` (`id_pesanan`, `id_pelanggan`, `id_karyawan`, `tanggal_pesanan`, `waktu_pesenan`, `total_harga`, `status_pesanan`, `metode_pembayaran`) VALUES
	(1, NULL, NULL, '2026-01-13', '18:07:31', 15000, 'Diproses', 'Tunai'),
	(2, NULL, NULL, '2026-01-13', '18:09:42', 50000, 'Diproses', 'Tunai'),
	(3, NULL, NULL, '2026-01-13', '18:14:08', 36000, 'Diproses', 'Tunai'),
	(4, NULL, NULL, '2026-01-13', '18:24:40', 50000, 'Diproses', 'Tunai'),
	(5, NULL, NULL, '2026-01-13', '18:27:20', 24000, 'Diproses', 'Tunai'),
	(6, NULL, NULL, '2026-01-13', '19:38:43', 48000, 'Diproses', 'Tunai'),
	(7, NULL, NULL, '2026-01-12', '20:10:54', 70000, 'Diproses', 'Tunai'),
	(8, NULL, NULL, '2026-01-11', '20:11:42', 80000, 'Diproses', 'Tunai');

-- Dumping structure for table ezzz_cemilan.produk
DROP TABLE IF EXISTS `produk`;
CREATE TABLE IF NOT EXISTS `produk` (
  `id_produk` int NOT NULL AUTO_INCREMENT,
  `nama_produk` varchar(100) DEFAULT NULL,
  `harga` int DEFAULT NULL,
  `kategori` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id_produk`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table ezzz_cemilan.produk: ~0 rows (approximately)
INSERT INTO `produk` (`id_produk`, `nama_produk`, `harga`, `kategori`) VALUES
	(1, 'Corndog Keju', 10000, 'Makanan'),
	(2, 'Corndog Sosis', 6000, 'Makanan'),
	(3, 'Corndog Coklat', 8000, 'Makanan');

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
