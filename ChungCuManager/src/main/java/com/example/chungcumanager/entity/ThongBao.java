package com.example.chungcumanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "thong_bao")
public class ThongBao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Column(name = "tieu_de", nullable = false)
    private String tieuDe;

    @NotBlank(message = "Nội dung không được để trống")
    @Column(name = "noi_dung", columnDefinition = "TEXT", nullable = false)
    private String noiDung;

    @Column(name = "ngay_dang")
    private LocalDate ngayDang;

    @NotBlank(message = "Người đăng không được để trống")
    @Column(name = "nguoi_dang", nullable = false)
    private String nguoiDang;
}

