-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 23, 2026 at 03:30 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `qldiem`
--

-- --------------------------------------------------------

--
-- Table structure for table `bang_diem`
--

CREATE TABLE `bang_diem` (
  `ma_lhp` varchar(20) NOT NULL,
  `ma_sv` varchar(15) NOT NULL,
  `diem_cc` decimal(4,2) DEFAULT NULL CHECK (`diem_cc` between 0 and 10),
  `diem_gk` decimal(4,2) DEFAULT NULL CHECK (`diem_gk` between 0 and 10),
  `diem_ck` decimal(4,2) DEFAULT NULL CHECK (`diem_ck` between 0 and 10),
  `diem_tk` decimal(4,2) DEFAULT NULL,
  `diem_chu` varchar(2) DEFAULT NULL,
  `diem_he4` decimal(2,1) DEFAULT NULL,
  `cam_thi` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `bang_diem`
--

INSERT INTO `bang_diem` (`ma_lhp`, `ma_sv`, `diem_cc`, `diem_gk`, `diem_ck`, `diem_tk`, `diem_chu`, `diem_he4`, `cam_thi`) VALUES
('LHP_BA101_261', 'SV26001', 10.00, 8.00, 7.00, 7.60, 'B', 3.0, 0),
('LHP_BA101_261', 'SV26010', 8.50, 8.00, 8.00, 8.05, 'B+', 3.5, 0),
('LHP_CS101_261', 'SV26001', 9.00, 8.50, 9.00, 8.85, 'A', 4.0, 0),
('LHP_CS101_261', 'SV26002', 8.50, 8.00, 8.50, 8.30, 'B+', 3.5, 0),
('LHP_CS101_261', 'SV26003', 8.00, 7.50, 8.00, 7.75, 'B', 3.0, 0),
('LHP_CS101_261', 'SV26004', 9.00, 9.00, 9.50, 9.30, 'A', 4.0, 0),
('LHP_CS101_261', 'SV26005', 7.00, 6.50, 7.00, 6.85, 'C+', 2.5, 0),
('LHP_CS101_261', 'SV26006', 8.00, 8.50, 8.00, 8.15, 'B+', 3.5, 0),
('LHP_CS101_261', 'SV26007', 6.00, 5.50, 6.00, 5.85, 'C', 2.0, 0),
('LHP_CS101_261', 'SV26008', 9.00, 8.00, 8.50, 8.40, 'B+', 3.5, 0),
('LHP_CS102_261', 'SV26001', 8.00, 8.50, 9.00, 8.75, 'A', 4.0, 0),
('LHP_CS102_261', 'SV26002', 9.00, 7.50, 8.00, 7.95, 'B', 3.0, 0),
('LHP_CS102_261', 'SV26003', 7.50, 8.00, 7.50, 7.65, 'B', 3.0, 0),
('LHP_CS102_261', 'SV26004', 9.50, 9.00, 9.00, 9.05, 'A', 4.0, 0),
('LHP_CS102_261', 'SV26005', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS102_261', 'SV26006', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS102_261', 'SV26007', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS102_261', 'SV26008', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS103_261', 'SV26001', 8.00, 7.00, 8.00, 7.70, 'B', 3.0, 0),
('LHP_CS103_261', 'SV26002', 8.50, 9.00, 8.50, 8.65, 'A', 4.0, 0),
('LHP_CS103_261', 'SV26003', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS103_261', 'SV26004', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS103_261', 'SV26005', 7.00, 7.50, 7.00, 7.15, 'B', 3.0, 0),
('LHP_CS103_261', 'SV26006', 9.00, 8.00, 9.00, 8.70, 'A', 4.0, 0),
('LHP_CS103_261', 'SV26007', NULL, NULL, NULL, NULL, NULL, NULL, 0),
('LHP_CS103_261', 'SV26008', NULL, NULL, NULL, NULL, NULL, NULL, 0);

--
-- Triggers `bang_diem`
--
DELIMITER $$
CREATE TRIGGER `trg_diem_khoa_insert` BEFORE INSERT ON `bang_diem` FOR EACH ROW BEGIN
    IF (SELECT h.da_dong_so FROM lop_hoc_phan l JOIN hoc_ky h ON h.ma_hk = l.ma_hk
        WHERE l.ma_lhp = NEW.ma_lhp) = 1 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Hoc ky da dong so, khong duoc nhap diem';
    END IF;
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `trg_diem_khoa_update` BEFORE UPDATE ON `bang_diem` FOR EACH ROW BEGIN
    IF (SELECT h.da_dong_so FROM lop_hoc_phan l JOIN hoc_ky h ON h.ma_hk = l.ma_hk
        WHERE l.ma_lhp = OLD.ma_lhp) = 1 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Hoc ky da dong so, khong duoc sua diem';
    END IF;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `buoi_hoc`
--

CREATE TABLE `buoi_hoc` (
  `ma_lhp` varchar(20) NOT NULL,
  `buoi_so` int(11) NOT NULL,
  `ngay_hoc` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `buoi_hoc`
--

INSERT INTO `buoi_hoc` (`ma_lhp`, `buoi_so`, `ngay_hoc`) VALUES
('LHP_BA101_261', 1, '2026-09-07'),
('LHP_BA101_261', 2, '2026-09-14'),
('LHP_BA101_261', 3, '2026-09-21'),
('LHP_BA101_261', 4, '2026-09-28'),
('LHP_BA101_261', 5, '2026-10-05'),
('LHP_BA101_261', 6, '2026-10-12'),
('LHP_BA101_261', 7, '2026-10-19'),
('LHP_BA101_261', 8, '2026-10-26'),
('LHP_BA101_261', 9, '2026-11-02'),
('LHP_BA101_261', 10, '2026-11-09'),
('LHP_BA101_261', 11, '2026-11-16'),
('LHP_BA101_261', 12, '2026-11-23'),
('LHP_BA101_261', 13, '2026-11-30'),
('LHP_BA101_261', 14, '2026-12-07'),
('LHP_BA101_261', 15, '2026-12-14'),
('LHP_CS101_261', 1, '2026-09-07'),
('LHP_CS101_261', 2, '2026-09-14'),
('LHP_CS101_261', 3, '2026-09-21'),
('LHP_CS101_261', 4, '2026-09-28'),
('LHP_CS101_261', 5, '2026-10-05'),
('LHP_CS101_261', 6, '2026-10-12'),
('LHP_CS101_261', 7, '2026-10-19'),
('LHP_CS101_261', 8, '2026-10-26'),
('LHP_CS101_261', 9, '2026-11-02'),
('LHP_CS101_261', 10, '2026-11-09'),
('LHP_CS101_261', 11, '2026-11-16'),
('LHP_CS101_261', 12, '2026-11-23'),
('LHP_CS101_261', 13, '2026-11-30'),
('LHP_CS101_261', 14, '2026-12-07'),
('LHP_CS101_261', 15, '2026-12-14'),
('LHP_CS102_261', 1, '2026-09-07'),
('LHP_CS102_261', 2, '2026-09-14'),
('LHP_CS102_261', 3, '2026-09-21'),
('LHP_CS102_261', 4, '2026-09-28'),
('LHP_CS102_261', 5, '2026-10-05'),
('LHP_CS102_261', 6, '2026-10-12'),
('LHP_CS102_261', 7, '2026-10-19'),
('LHP_CS102_261', 8, '2026-10-26'),
('LHP_CS102_261', 9, '2026-11-02'),
('LHP_CS102_261', 10, '2026-11-09'),
('LHP_CS102_261', 11, '2026-11-16'),
('LHP_CS102_261', 12, '2026-11-23'),
('LHP_CS102_261', 13, '2026-11-30'),
('LHP_CS102_261', 14, '2026-12-07'),
('LHP_CS102_261', 15, '2026-12-14'),
('LHP_CS103_261', 1, '2026-09-07'),
('LHP_CS103_261', 2, '2026-09-14'),
('LHP_CS103_261', 3, '2026-09-21'),
('LHP_CS103_261', 4, '2026-09-28'),
('LHP_CS103_261', 5, '2026-10-05'),
('LHP_CS103_261', 6, '2026-10-12'),
('LHP_CS103_261', 7, '2026-10-19'),
('LHP_CS103_261', 8, '2026-10-26'),
('LHP_CS103_261', 9, '2026-11-02'),
('LHP_CS103_261', 10, '2026-11-09'),
('LHP_CS103_261', 11, '2026-11-16'),
('LHP_CS103_261', 12, '2026-11-23'),
('LHP_CS103_261', 13, '2026-11-30'),
('LHP_CS103_261', 14, '2026-12-07'),
('LHP_CS103_261', 15, '2026-12-14');

-- --------------------------------------------------------

--
-- Table structure for table `cau_hinh`
--

CREATE TABLE `cau_hinh` (
  `ten_cau_hinh` varchar(50) NOT NULL,
  `gia_tri` varchar(100) NOT NULL,
  `mo_ta` varchar(200) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `cau_hinh`
--

INSERT INTO `cau_hinh` (`ten_cau_hinh`, `gia_tri`, `mo_ta`) VALUES
('NAM_HOC_HIEN_TAI', '2026-2027', 'Nam hoc dang hien thi tren trang chu'),
('NGUONG_NGHI', '20', 'Ty le % vang toi da, vuot qua se bi cam thi');

-- --------------------------------------------------------

--
-- Table structure for table `diem_danh`
--

CREATE TABLE `diem_danh` (
  `ma_lhp` varchar(20) NOT NULL,
  `ma_sv` varchar(15) NOT NULL,
  `buoi_so` int(11) NOT NULL,
  `ngay_hoc` date DEFAULT NULL,
  `trang_thai` enum('CHUA_DIEM_DANH','CO_MAT','VANG_CO_PHEP','VANG_KHONG_PHEP') NOT NULL DEFAULT 'CHUA_DIEM_DANH'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `diem_danh`
--

INSERT INTO `diem_danh` (`ma_lhp`, `ma_sv`, `buoi_so`, `ngay_hoc`, `trang_thai`) VALUES
('LHP_BA101_261', 'SV26001', 1, '2026-09-07', 'CO_MAT'),
('LHP_BA101_261', 'SV26010', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26001', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26002', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 6, '2026-10-12', 'VANG_CO_PHEP'),
('LHP_CS101_261', 'SV26003', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26003', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26004', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 4, '2026-09-28', 'VANG_CO_PHEP'),
('LHP_CS101_261', 'SV26005', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 9, '2026-11-02', 'VANG_CO_PHEP'),
('LHP_CS101_261', 'SV26005', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26005', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26006', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 2, '2026-09-14', 'VANG_KHONG_PHEP'),
('LHP_CS101_261', 'SV26007', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 5, '2026-10-05', 'VANG_KHONG_PHEP'),
('LHP_CS101_261', 'SV26007', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 8, '2026-10-26', 'VANG_KHONG_PHEP'),
('LHP_CS101_261', 'SV26007', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 11, '2026-11-16', 'VANG_KHONG_PHEP'),
('LHP_CS101_261', 'SV26007', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26007', 15, '2026-12-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 1, '2026-09-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 2, '2026-09-14', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 3, '2026-09-21', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 4, '2026-09-28', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 5, '2026-10-05', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 6, '2026-10-12', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 7, '2026-10-19', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 8, '2026-10-26', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 9, '2026-11-02', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 10, '2026-11-09', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 11, '2026-11-16', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 12, '2026-11-23', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 13, '2026-11-30', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 14, '2026-12-07', 'CO_MAT'),
('LHP_CS101_261', 'SV26008', 15, '2026-12-14', 'CO_MAT');

-- --------------------------------------------------------

--
-- Table structure for table `giang_vien`
--

CREATE TABLE `giang_vien` (
  `ma_gv` varchar(10) NOT NULL,
  `ho_ten` varchar(100) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `sdt` varchar(15) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `giang_vien`
--

INSERT INTO `giang_vien` (`ma_gv`, `ho_ten`, `email`, `sdt`) VALUES
('GV001', 'Nguyễn Minh Anh', 'minhanh@example.edu.vn', '0901000001'),
('GV002', 'Trần Quốc Bảo', 'quocbao@example.edu.vn', '0901000002'),
('GV003', 'Lê Thu Hà', 'thuha@example.edu.vn', '0901000003');

-- --------------------------------------------------------

--
-- Table structure for table `hoc_ky`
--

CREATE TABLE `hoc_ky` (
  `ma_hk` varchar(10) NOT NULL,
  `ten_hk` varchar(50) NOT NULL,
  `nam_hoc` varchar(9) NOT NULL,
  `da_dong_so` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `hoc_ky`
--

INSERT INTO `hoc_ky` (`ma_hk`, `ten_hk`, `nam_hoc`, `da_dong_so`) VALUES
('2026_1', 'Học kỳ 1', '2026-2027', 0),
('2026_2', 'Học kỳ 2', '2026-2027', 0);

-- --------------------------------------------------------

--
-- Table structure for table `khoa`
--

CREATE TABLE `khoa` (
  `ma_khoa` varchar(10) NOT NULL,
  `ten_khoa` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `khoa`
--

INSERT INTO `khoa` (`ma_khoa`, `ten_khoa`) VALUES
('CNTT', 'Công nghệ thông tin'),
('QTKD', 'Quản trị kinh doanh');

-- --------------------------------------------------------

--
-- Table structure for table `khoa_hoc`
--

CREATE TABLE `khoa_hoc` (
  `ma_khoa_hoc` varchar(10) NOT NULL,
  `nam_bat_dau` int(11) NOT NULL,
  `nam_ket_thuc` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `khoa_hoc`
--

INSERT INTO `khoa_hoc` (`ma_khoa_hoc`, `nam_bat_dau`, `nam_ket_thuc`) VALUES
('K2024', 2024, 2028),
('K2025', 2025, 2029),
('K2026', 2026, 2030);

-- --------------------------------------------------------

--
-- Table structure for table `khung_ctdt`
--

CREATE TABLE `khung_ctdt` (
  `ma_nganh` varchar(10) NOT NULL,
  `ma_khoa_hoc` varchar(10) NOT NULL,
  `ma_mon` varchar(10) NOT NULL,
  `loai_mon` enum('BAT_BUOC','TU_CHON') NOT NULL DEFAULT 'BAT_BUOC',
  `hoc_ky_du_kien` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `khung_ctdt`
--

INSERT INTO `khung_ctdt` (`ma_nganh`, `ma_khoa_hoc`, `ma_mon`, `loai_mon`, `hoc_ky_du_kien`) VALUES
('HTTT', 'K2026', 'CS101', 'BAT_BUOC', 1),
('HTTT', 'K2026', 'CS102', 'BAT_BUOC', 2),
('HTTT', 'K2026', 'CS103', 'BAT_BUOC', 2),
('HTTT', 'K2026', 'CS104', 'TU_CHON', 3),
('KTPM', 'K2026', 'CS101', 'BAT_BUOC', 1),
('KTPM', 'K2026', 'CS103', 'BAT_BUOC', 2),
('KTPM', 'K2026', 'CS104', 'TU_CHON', 3),
('QTKD', 'K2026', 'BA101', 'BAT_BUOC', 1);

-- --------------------------------------------------------

--
-- Table structure for table `lop`
--

CREATE TABLE `lop` (
  `ma_lop` varchar(15) NOT NULL,
  `ten_lop` varchar(100) NOT NULL,
  `ma_nganh` varchar(10) NOT NULL,
  `ma_khoa_hoc` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `lop`
--

INSERT INTO `lop` (`ma_lop`, `ten_lop`, `ma_nganh`, `ma_khoa_hoc`) VALUES
('HTTT-K2026', 'Hệ thống thông tin K2026', 'HTTT', 'K2026'),
('KTPM-K2026', 'Kỹ thuật phần mềm K2026', 'KTPM', 'K2026'),
('QTKD-K2026', 'Quản trị kinh doanh K2026', 'QTKD', 'K2026');

-- --------------------------------------------------------

--
-- Table structure for table `lop_hoc_phan`
--

CREATE TABLE `lop_hoc_phan` (
  `ma_lhp` varchar(20) NOT NULL,
  `ma_mon` varchar(10) NOT NULL,
  `ma_hk` varchar(10) NOT NULL,
  `ma_gv` varchar(10) DEFAULT NULL,
  `si_so` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `lop_hoc_phan`
--

INSERT INTO `lop_hoc_phan` (`ma_lhp`, `ma_mon`, `ma_hk`, `ma_gv`, `si_so`) VALUES
('LHP_BA101_261', 'BA101', '2026_1', 'GV003', 0),
('LHP_CS101_261', 'CS101', '2026_1', 'GV001', 8),
('LHP_CS102_261', 'CS102', '2026_1', 'GV002', 8),
('LHP_CS103_261', 'CS103', '2026_1', 'GV001', 8);

-- --------------------------------------------------------

--
-- Table structure for table `mon_hoc`
--

CREATE TABLE `mon_hoc` (
  `ma_mon` varchar(10) NOT NULL,
  `ten_mon` varchar(100) NOT NULL,
  `so_tin_chi` int(11) NOT NULL CHECK (`so_tin_chi` > 0),
  `tong_so_buoi` int(11) NOT NULL DEFAULT 15,
  `trong_so_cc` int(11) NOT NULL DEFAULT 10,
  `trong_so_gk` int(11) NOT NULL DEFAULT 30,
  `trong_so_ck` int(11) NOT NULL DEFAULT 60
) ;

--
-- Dumping data for table `mon_hoc`
--

INSERT INTO `mon_hoc` (`ma_mon`, `ten_mon`, `so_tin_chi`, `tong_so_buoi`, `trong_so_cc`, `trong_so_gk`, `trong_so_ck`) VALUES
('BA101', 'Nguyên lý quản trị', 3, 15, 10, 30, 60),
('CS101', 'Nhập môn lập trình', 3, 15, 10, 30, 60),
('CS102', 'Cơ sở dữ liệu', 3, 15, 10, 30, 60),
('CS103', 'Cấu trúc dữ liệu và giải thuật', 4, 15, 10, 30, 60),
('CS104', 'Phân tích thiết kế hệ thống', 3, 15, 10, 30, 60);

-- --------------------------------------------------------

--
-- Table structure for table `nganh`
--

CREATE TABLE `nganh` (
  `ma_nganh` varchar(10) NOT NULL,
  `ten_nganh` varchar(100) NOT NULL,
  `ma_khoa` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `nganh`
--

INSERT INTO `nganh` (`ma_nganh`, `ten_nganh`, `ma_khoa`) VALUES
('HTTT', 'Hệ thống thông tin', 'CNTT'),
('KTPM', 'Kỹ thuật phần mềm', 'CNTT'),
('QTKD', 'Quản trị kinh doanh', 'QTKD');

-- --------------------------------------------------------

--
-- Table structure for table `quy_doi_diem`
--

CREATE TABLE `quy_doi_diem` (
  `diem_chu` varchar(2) NOT NULL,
  `tu_diem` decimal(3,1) NOT NULL,
  `den_diem` decimal(3,1) NOT NULL,
  `diem_he4` decimal(2,1) NOT NULL,
  `xep_loai` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `quy_doi_diem`
--

INSERT INTO `quy_doi_diem` (`diem_chu`, `tu_diem`, `den_diem`, `diem_he4`, `xep_loai`) VALUES
('A', 8.5, 10.0, 4.0, 'Xuat sac / Gioi'),
('B', 7.0, 7.9, 3.0, 'Kha'),
('B+', 8.0, 8.4, 3.5, 'Kha'),
('C', 5.5, 6.4, 2.0, 'Trung binh'),
('C+', 6.5, 6.9, 2.5, 'Trung binh'),
('D', 4.0, 4.9, 1.0, 'Yeu'),
('D+', 5.0, 5.4, 1.5, 'Yeu'),
('F', 0.0, 3.9, 0.0, 'Kem');

-- --------------------------------------------------------

--
-- Table structure for table `sinh_vien`
--

CREATE TABLE `sinh_vien` (
  `ma_sv` varchar(15) NOT NULL,
  `ho_ten` varchar(100) NOT NULL,
  `ngay_sinh` date DEFAULT NULL,
  `gioi_tinh` enum('NAM','NU','KHAC') DEFAULT 'NAM',
  `email` varchar(100) DEFAULT NULL,
  `sdt` varchar(15) DEFAULT NULL,
  `dia_chi` varchar(200) DEFAULT NULL,
  `ma_lop` varchar(15) NOT NULL,
  `trang_thai` enum('DANG_HOC','BAO_LUU','THOI_HOC','TOT_NGHIEP') NOT NULL DEFAULT 'DANG_HOC'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `sinh_vien`
--

INSERT INTO `sinh_vien` (`ma_sv`, `ho_ten`, `ngay_sinh`, `gioi_tinh`, `email`, `sdt`, `dia_chi`, `ma_lop`, `trang_thai`) VALUES
('SV26001', 'Nguyễn An Bình', '2007-02-14', 'NAM', 'sv26001@example.edu.vn', '0912000001', 'Hà Nội', 'HTTT-K2026', 'DANG_HOC'),
('SV26002', 'Trần Bảo Châu', '2007-05-21', 'NU', 'sv26002@example.edu.vn', '0912000002', 'Hải Phòng', 'HTTT-K2026', 'DANG_HOC'),
('SV26003', 'Lê Minh Đức', '2007-08-09', 'NAM', 'sv26003@example.edu.vn', '0912000003', 'Đà Nẵng', 'HTTT-K2026', 'DANG_HOC'),
('SV26004', 'Phạm Gia Hân', '2007-11-30', 'NU', 'sv26004@example.edu.vn', '0912000004', 'Hồ Chí Minh', 'HTTT-K2026', 'DANG_HOC'),
('SV26005', 'Võ Hoàng Long', '2007-01-18', 'NAM', 'sv26005@example.edu.vn', '0912000005', 'Cần Thơ', 'HTTT-K2026', 'DANG_HOC'),
('SV26006', 'Đặng Thu Mai', '2007-04-03', 'NU', 'sv26006@example.edu.vn', '0912000006', 'Huế', 'HTTT-K2026', 'DANG_HOC'),
('SV26007', 'Bùi Nhật Nam', '2007-06-27', 'NAM', 'sv26007@example.edu.vn', '0912000007', 'Quảng Ninh', 'HTTT-K2026', 'DANG_HOC'),
('SV26008', 'Hoàng Khánh Vy', '2007-09-12', 'NU', 'sv26008@example.edu.vn', '0912000008', 'Nghệ An', 'HTTT-K2026', 'DANG_HOC'),
('SV26009', 'Đỗ Thành Đạt', '2007-03-11', 'NAM', 'sv26009@example.edu.vn', '0912000009', 'Hà Nội', 'KTPM-K2026', 'DANG_HOC'),
('SV26010', 'Nguyễn Ngọc Lan', '2007-12-02', 'NU', 'sv26010@example.edu.vn', '0912000010', 'Hải Dương', 'QTKD-K2026', 'DANG_HOC');

-- --------------------------------------------------------

--
-- Table structure for table `tai_khoan`
--

CREATE TABLE `tai_khoan` (
  `ma_tk` int(11) NOT NULL,
  `ten_dn` varchar(50) NOT NULL,
  `mat_khau` varchar(64) NOT NULL,
  `vai_tro` enum('ADMIN','GIAO_VU','GIANG_VIEN') NOT NULL DEFAULT 'GIAO_VU',
  `ma_gv` varchar(10) DEFAULT NULL,
  `kich_hoat` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `tai_khoan`
--

INSERT INTO `tai_khoan` (`ma_tk`, `ten_dn`, `mat_khau`, `vai_tro`, `ma_gv`, `kich_hoat`) VALUES
(1, 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN', NULL, 1),
(2, 'giangvien', 'd2b228e51dcdc29d38314cfa9409001442ea23c51c91e67cd0e6270e0d7f9d5c', 'GIANG_VIEN', 'GV001', 1),
(3, 'giaovu', 'c3345abf7733408d4f350492905acb424fe1fe45a1cbe92de8deb48ff7fa610e', 'GIAO_VU', NULL, 1),
(4, 'giangvien2', 'd2b228e51dcdc29d38314cfa9409001442ea23c51c91e67cd0e6270e0d7f9d5c', 'GIANG_VIEN', 'GV002', 1),
(5, 'giangvien3', 'd2b228e51dcdc29d38314cfa9409001442ea23c51c91e67cd0e6270e0d7f9d5c', 'GIANG_VIEN', 'GV003', 1);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_gpa_tich_luy`
-- (See below for the actual view)
--
CREATE TABLE `v_gpa_tich_luy` (
`ma_sv` varchar(15)
,`tong_tin_chi` decimal(32,0)
,`gpa` decimal(36,2)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_ket_qua_mon`
-- (See below for the actual view)
--
CREATE TABLE `v_ket_qua_mon` (
`ma_sv` varchar(15)
,`ma_mon` varchar(10)
,`diem_he4` decimal(2,1)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_ty_le_nghi`
-- (See below for the actual view)
--
CREATE TABLE `v_ty_le_nghi` (
`ma_lhp` varchar(20)
,`ma_sv` varchar(15)
,`ho_ten` varchar(100)
,`so_buoi_nghi` decimal(23,0)
,`tong_so_buoi` int(11)
,`ty_le_nghi` decimal(28,1)
,`vuot_nguong` int(1)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_xet_tot_nghiep`
-- (See below for the actual view)
--
CREATE TABLE `v_xet_tot_nghiep` (
`ma_sv` varchar(15)
,`ho_ten` varchar(100)
,`ma_nganh` varchar(10)
,`ma_khoa_hoc` varchar(10)
,`tc_bat_buoc` int(11)
,`tc_tu_chon` int(11)
,`gpa_toi_thieu` decimal(3,2)
,`tc_bat_buoc_dat` decimal(32,0)
,`tc_tu_chon_dat` decimal(32,0)
,`gpa` decimal(36,2)
);

-- --------------------------------------------------------

--
-- Table structure for table `yeu_cau_tot_nghiep`
--

CREATE TABLE `yeu_cau_tot_nghiep` (
  `ma_nganh` varchar(10) NOT NULL,
  `ma_khoa_hoc` varchar(10) NOT NULL,
  `tc_bat_buoc` int(11) NOT NULL,
  `tc_tu_chon` int(11) NOT NULL,
  `gpa_toi_thieu` decimal(3,2) NOT NULL DEFAULT 2.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `yeu_cau_tot_nghiep`
--

INSERT INTO `yeu_cau_tot_nghiep` (`ma_nganh`, `ma_khoa_hoc`, `tc_bat_buoc`, `tc_tu_chon`, `gpa_toi_thieu`) VALUES
('HTTT', 'K2026', 10, 3, 2.00),
('KTPM', 'K2026', 7, 3, 2.00),
('QTKD', 'K2026', 3, 0, 2.00);

-- --------------------------------------------------------

--
-- Structure for view `v_gpa_tich_luy`
--
DROP TABLE IF EXISTS `v_gpa_tich_luy`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_gpa_tich_luy`  AS SELECT `kq`.`ma_sv` AS `ma_sv`, sum(`m`.`so_tin_chi`) AS `tong_tin_chi`, round(sum(`kq`.`diem_he4` * `m`.`so_tin_chi`) / sum(`m`.`so_tin_chi`),2) AS `gpa` FROM (`v_ket_qua_mon` `kq` join `mon_hoc` `m` on(`m`.`ma_mon` = `kq`.`ma_mon`)) GROUP BY `kq`.`ma_sv` ;

-- --------------------------------------------------------

--
-- Structure for view `v_ket_qua_mon`
--
DROP TABLE IF EXISTS `v_ket_qua_mon`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_ket_qua_mon`  AS SELECT `bd`.`ma_sv` AS `ma_sv`, `l`.`ma_mon` AS `ma_mon`, max(`bd`.`diem_he4`) AS `diem_he4` FROM (`bang_diem` `bd` join `lop_hoc_phan` `l` on(`l`.`ma_lhp` = `bd`.`ma_lhp`)) WHERE `bd`.`diem_he4` is not null GROUP BY `bd`.`ma_sv`, `l`.`ma_mon` ;

-- --------------------------------------------------------

--
-- Structure for view `v_ty_le_nghi`
--
DROP TABLE IF EXISTS `v_ty_le_nghi`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_ty_le_nghi`  AS SELECT `d`.`ma_lhp` AS `ma_lhp`, `d`.`ma_sv` AS `ma_sv`, `sv`.`ho_ten` AS `ho_ten`, sum(`d`.`trang_thai` <> 'CO_MAT') AS `so_buoi_nghi`, `m`.`tong_so_buoi` AS `tong_so_buoi`, round(sum(`d`.`trang_thai` <> 'CO_MAT') * 100 / `m`.`tong_so_buoi`,1) AS `ty_le_nghi`, sum(`d`.`trang_thai` <> 'CO_MAT') * 100 / `m`.`tong_so_buoi` > (select cast(`cau_hinh`.`gia_tri` as decimal(5,2)) from `cau_hinh` where `cau_hinh`.`ten_cau_hinh` = 'NGUONG_NGHI') AS `vuot_nguong` FROM (((`diem_danh` `d` join `sinh_vien` `sv` on(`sv`.`ma_sv` = `d`.`ma_sv`)) join `lop_hoc_phan` `l` on(`l`.`ma_lhp` = `d`.`ma_lhp`)) join `mon_hoc` `m` on(`m`.`ma_mon` = `l`.`ma_mon`)) GROUP BY `d`.`ma_lhp`, `d`.`ma_sv`, `sv`.`ho_ten`, `m`.`tong_so_buoi` ;

-- --------------------------------------------------------

--
-- Structure for view `v_xet_tot_nghiep`
--
DROP TABLE IF EXISTS `v_xet_tot_nghiep`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_xet_tot_nghiep`  AS SELECT `sv`.`ma_sv` AS `ma_sv`, `sv`.`ho_ten` AS `ho_ten`, `l`.`ma_nganh` AS `ma_nganh`, `l`.`ma_khoa_hoc` AS `ma_khoa_hoc`, `y`.`tc_bat_buoc` AS `tc_bat_buoc`, `y`.`tc_tu_chon` AS `tc_tu_chon`, `y`.`gpa_toi_thieu` AS `gpa_toi_thieu`, coalesce(sum(case when `k`.`loai_mon` = 'BAT_BUOC' and `kq`.`diem_he4` >= 1.0 then `m`.`so_tin_chi` end),0) AS `tc_bat_buoc_dat`, coalesce(sum(case when `k`.`loai_mon` = 'TU_CHON' and `kq`.`diem_he4` >= 1.0 then `m`.`so_tin_chi` end),0) AS `tc_tu_chon_dat`, round(sum(`kq`.`diem_he4` * `m`.`so_tin_chi`) / nullif(sum(case when `kq`.`diem_he4` is not null then `m`.`so_tin_chi` end),0),2) AS `gpa` FROM (((((`sinh_vien` `sv` join `lop` `l` on(`l`.`ma_lop` = `sv`.`ma_lop`)) join `yeu_cau_tot_nghiep` `y` on(`y`.`ma_nganh` = `l`.`ma_nganh` and `y`.`ma_khoa_hoc` = `l`.`ma_khoa_hoc`)) left join `khung_ctdt` `k` on(`k`.`ma_nganh` = `l`.`ma_nganh` and `k`.`ma_khoa_hoc` = `l`.`ma_khoa_hoc`)) left join `mon_hoc` `m` on(`m`.`ma_mon` = `k`.`ma_mon`)) left join `v_ket_qua_mon` `kq` on(`kq`.`ma_sv` = `sv`.`ma_sv` and `kq`.`ma_mon` = `k`.`ma_mon`)) GROUP BY `sv`.`ma_sv`, `sv`.`ho_ten`, `l`.`ma_nganh`, `l`.`ma_khoa_hoc`, `y`.`tc_bat_buoc`, `y`.`tc_tu_chon`, `y`.`gpa_toi_thieu` ;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bang_diem`
--
ALTER TABLE `bang_diem`
  ADD PRIMARY KEY (`ma_lhp`,`ma_sv`),
  ADD KEY `ma_sv` (`ma_sv`),
  ADD KEY `diem_chu` (`diem_chu`);

--
-- Indexes for table `buoi_hoc`
--
ALTER TABLE `buoi_hoc`
  ADD PRIMARY KEY (`ma_lhp`,`buoi_so`);

--
-- Indexes for table `cau_hinh`
--
ALTER TABLE `cau_hinh`
  ADD PRIMARY KEY (`ten_cau_hinh`);

--
-- Indexes for table `diem_danh`
--
ALTER TABLE `diem_danh`
  ADD PRIMARY KEY (`ma_lhp`,`ma_sv`,`buoi_so`),
  ADD KEY `fk_diem_danh_buoi_hoc` (`ma_lhp`,`buoi_so`);

--
-- Indexes for table `giang_vien`
--
ALTER TABLE `giang_vien`
  ADD PRIMARY KEY (`ma_gv`);

--
-- Indexes for table `hoc_ky`
--
ALTER TABLE `hoc_ky`
  ADD PRIMARY KEY (`ma_hk`);

--
-- Indexes for table `khoa`
--
ALTER TABLE `khoa`
  ADD PRIMARY KEY (`ma_khoa`);

--
-- Indexes for table `khoa_hoc`
--
ALTER TABLE `khoa_hoc`
  ADD PRIMARY KEY (`ma_khoa_hoc`);

--
-- Indexes for table `khung_ctdt`
--
ALTER TABLE `khung_ctdt`
  ADD PRIMARY KEY (`ma_nganh`,`ma_khoa_hoc`,`ma_mon`),
  ADD KEY `ma_khoa_hoc` (`ma_khoa_hoc`),
  ADD KEY `ma_mon` (`ma_mon`);

--
-- Indexes for table `lop`
--
ALTER TABLE `lop`
  ADD PRIMARY KEY (`ma_lop`),
  ADD KEY `ma_nganh` (`ma_nganh`),
  ADD KEY `ma_khoa_hoc` (`ma_khoa_hoc`);

--
-- Indexes for table `lop_hoc_phan`
--
ALTER TABLE `lop_hoc_phan`
  ADD PRIMARY KEY (`ma_lhp`),
  ADD KEY `ma_mon` (`ma_mon`),
  ADD KEY `ma_hk` (`ma_hk`),
  ADD KEY `ma_gv` (`ma_gv`);

--
-- Indexes for table `mon_hoc`
--
ALTER TABLE `mon_hoc`
  ADD PRIMARY KEY (`ma_mon`);

--
-- Indexes for table `nganh`
--
ALTER TABLE `nganh`
  ADD PRIMARY KEY (`ma_nganh`),
  ADD KEY `ma_khoa` (`ma_khoa`);

--
-- Indexes for table `quy_doi_diem`
--
ALTER TABLE `quy_doi_diem`
  ADD PRIMARY KEY (`diem_chu`);

--
-- Indexes for table `sinh_vien`
--
ALTER TABLE `sinh_vien`
  ADD PRIMARY KEY (`ma_sv`),
  ADD KEY `ma_lop` (`ma_lop`);

--
-- Indexes for table `tai_khoan`
--
ALTER TABLE `tai_khoan`
  ADD PRIMARY KEY (`ma_tk`),
  ADD UNIQUE KEY `ten_dn` (`ten_dn`),
  ADD KEY `ma_gv` (`ma_gv`);

--
-- Indexes for table `yeu_cau_tot_nghiep`
--
ALTER TABLE `yeu_cau_tot_nghiep`
  ADD PRIMARY KEY (`ma_nganh`,`ma_khoa_hoc`),
  ADD KEY `ma_khoa_hoc` (`ma_khoa_hoc`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `tai_khoan`
--
ALTER TABLE `tai_khoan`
  MODIFY `ma_tk` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bang_diem`
--
ALTER TABLE `bang_diem`
  ADD CONSTRAINT `bang_diem_ibfk_1` FOREIGN KEY (`ma_lhp`) REFERENCES `lop_hoc_phan` (`ma_lhp`) ON DELETE CASCADE,
  ADD CONSTRAINT `bang_diem_ibfk_2` FOREIGN KEY (`ma_sv`) REFERENCES `sinh_vien` (`ma_sv`) ON DELETE CASCADE,
  ADD CONSTRAINT `bang_diem_ibfk_3` FOREIGN KEY (`diem_chu`) REFERENCES `quy_doi_diem` (`diem_chu`);

--
-- Constraints for table `buoi_hoc`
--
ALTER TABLE `buoi_hoc`
  ADD CONSTRAINT `buoi_hoc_ibfk_1` FOREIGN KEY (`ma_lhp`) REFERENCES `lop_hoc_phan` (`ma_lhp`) ON DELETE CASCADE;

--
-- Constraints for table `diem_danh`
--
ALTER TABLE `diem_danh`
  ADD CONSTRAINT `diem_danh_ibfk_1` FOREIGN KEY (`ma_lhp`,`ma_sv`) REFERENCES `bang_diem` (`ma_lhp`, `ma_sv`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_diem_danh_buoi_hoc` FOREIGN KEY (`ma_lhp`,`buoi_so`) REFERENCES `buoi_hoc` (`ma_lhp`, `buoi_so`) ON DELETE CASCADE;

--
-- Constraints for table `khung_ctdt`
--
ALTER TABLE `khung_ctdt`
  ADD CONSTRAINT `khung_ctdt_ibfk_1` FOREIGN KEY (`ma_nganh`) REFERENCES `nganh` (`ma_nganh`),
  ADD CONSTRAINT `khung_ctdt_ibfk_2` FOREIGN KEY (`ma_khoa_hoc`) REFERENCES `khoa_hoc` (`ma_khoa_hoc`),
  ADD CONSTRAINT `khung_ctdt_ibfk_3` FOREIGN KEY (`ma_mon`) REFERENCES `mon_hoc` (`ma_mon`);

--
-- Constraints for table `lop`
--
ALTER TABLE `lop`
  ADD CONSTRAINT `lop_ibfk_1` FOREIGN KEY (`ma_nganh`) REFERENCES `nganh` (`ma_nganh`),
  ADD CONSTRAINT `lop_ibfk_2` FOREIGN KEY (`ma_khoa_hoc`) REFERENCES `khoa_hoc` (`ma_khoa_hoc`);

--
-- Constraints for table `lop_hoc_phan`
--
ALTER TABLE `lop_hoc_phan`
  ADD CONSTRAINT `lop_hoc_phan_ibfk_1` FOREIGN KEY (`ma_mon`) REFERENCES `mon_hoc` (`ma_mon`),
  ADD CONSTRAINT `lop_hoc_phan_ibfk_2` FOREIGN KEY (`ma_hk`) REFERENCES `hoc_ky` (`ma_hk`),
  ADD CONSTRAINT `lop_hoc_phan_ibfk_3` FOREIGN KEY (`ma_gv`) REFERENCES `giang_vien` (`ma_gv`) ON DELETE SET NULL;

--
-- Constraints for table `nganh`
--
ALTER TABLE `nganh`
  ADD CONSTRAINT `nganh_ibfk_1` FOREIGN KEY (`ma_khoa`) REFERENCES `khoa` (`ma_khoa`);

--
-- Constraints for table `sinh_vien`
--
ALTER TABLE `sinh_vien`
  ADD CONSTRAINT `sinh_vien_ibfk_1` FOREIGN KEY (`ma_lop`) REFERENCES `lop` (`ma_lop`);

--
-- Constraints for table `tai_khoan`
--
ALTER TABLE `tai_khoan`
  ADD CONSTRAINT `tai_khoan_ibfk_1` FOREIGN KEY (`ma_gv`) REFERENCES `giang_vien` (`ma_gv`) ON DELETE SET NULL;

--
-- Constraints for table `yeu_cau_tot_nghiep`
--
ALTER TABLE `yeu_cau_tot_nghiep`
  ADD CONSTRAINT `yeu_cau_tot_nghiep_ibfk_1` FOREIGN KEY (`ma_nganh`) REFERENCES `nganh` (`ma_nganh`),
  ADD CONSTRAINT `yeu_cau_tot_nghiep_ibfk_2` FOREIGN KEY (`ma_khoa_hoc`) REFERENCES `khoa_hoc` (`ma_khoa_hoc`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
