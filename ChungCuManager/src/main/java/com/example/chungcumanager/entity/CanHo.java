package com.example.chungcumanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@Entity
@Table(name = "can_ho")
public class CanHo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Mã căn hộ không được để trống")
    @Column(name = "ma_can_ho", unique = true, nullable = false)
    private String maCanHo;

    @NotNull(message = "Tầng không được để trống")
    @Column(name = "tang", nullable = false)
    private Integer tang;

    @NotNull(message = "Diện tích không được để trống")
    @Positive(message = "Diện tích phải lớn hơn 0")
    @Column(name = "dien_tich", nullable = false)
    private Double dienTich;

    @NotBlank(message = "Trạng thái không được để trống")
    @Column(name = "trang_thai", nullable = false)
    private String trangThai = "Đang sử dụng";
}

