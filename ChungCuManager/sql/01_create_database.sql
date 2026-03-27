-- =============================================
-- Tạo Database quanlychungcu
-- Chạy trong HeidiSQL
-- =============================================

CREATE DATABASE IF NOT EXISTS quanlychungcu
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE quanlychungcu;

CREATE TABLE IF NOT EXISTS can_ho (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ma_can_ho VARCHAR(20) NOT NULL UNIQUE,
    tang INT NOT NULL,
    dien_tich DOUBLE NOT NULL,
    trang_thai VARCHAR(50) NOT NULL DEFAULT 'Đang sử dụng'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS cu_dan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ho_ten VARCHAR(100) NOT NULL,
    cccd VARCHAR(20) NOT NULL UNIQUE,
    sdt VARCHAR(15),
    email VARCHAR(100),
    can_ho_id INT,
    FOREIGN KEY (can_ho_id) REFERENCES can_ho(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS hoa_don (
    id INT AUTO_INCREMENT PRIMARY KEY,
    can_ho_id INT NOT NULL,
    thang INT NOT NULL,
    nam INT NOT NULL,
    so_tien DOUBLE NOT NULL,
    ngay_tao DATE,
    trang_thai_thanh_toan VARCHAR(20) NOT NULL DEFAULT 'CHUA_DONG',
    FOREIGN KEY (can_ho_id) REFERENCES can_ho(id) ON DELETE CASCADE,
    UNIQUE KEY uq_hoadon (can_ho_id, thang, nam)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS phan_anh (
    id INT AUTO_INCREMENT PRIMARY KEY,
    can_ho_id INT NOT NULL,
    noi_dung TEXT NOT NULL,
    hinh_anh VARCHAR(255),
    ngay_gui DATE,
    trang_thai_xu_ly VARCHAR(50) NOT NULL DEFAULT 'Chưa xử lý',
    FOREIGN KEY (can_ho_id) REFERENCES can_ho(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS thong_bao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tieu_de VARCHAR(200) NOT NULL,
    noi_dung TEXT NOT NULL,
    ngay_dang DATE,
    nguoi_dang VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS tai_khoan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255),
    role VARCHAR(20) NOT NULL DEFAULT 'RESIDENT',
    can_ho_id INT,
    FOREIGN KEY (can_ho_id) REFERENCES can_ho(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
