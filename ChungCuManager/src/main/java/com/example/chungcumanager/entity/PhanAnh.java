package com.example.chungcumanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "phan_anh")
public class PhanAnh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Căn hộ không được để trống")
    @ManyToOne
    @JoinColumn(name = "can_ho_id", nullable = false)
    private CanHo canHo;

    @NotBlank(message = "Nội dung không được để trống")
    @Column(name = "noi_dung", columnDefinition = "TEXT", nullable = false)
    private String noiDung;

    // Đường dẫn file ảnh upload (nullable)
    @Column(name = "hinh_anh")
    private String hinhAnh;

    @Column(name = "ngay_gui")
    private LocalDate ngayGui;

    // Chưa xử lý / Đang xử lý / Đã xử lý
    @Column(name = "trang_thai_xu_ly", nullable = false)
    private String trangThaiXuLy = "Chưa xử lý";
}

