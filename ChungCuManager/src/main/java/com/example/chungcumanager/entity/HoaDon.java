package com.example.chungcumanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "hoa_don", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"can_ho_id", "thang", "nam"})
})
public class HoaDon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Căn hộ không được để trống")
    @ManyToOne
    @JoinColumn(name = "can_ho_id", nullable = false)
    private CanHo canHo;

    @NotNull(message = "Tháng không được để trống")
    @Min(value = 1, message = "Tháng phải từ 1 đến 12")
    @Max(value = 12, message = "Tháng phải từ 1 đến 12")
    @Column(name = "thang", nullable = false)
    private Integer thang;

    @NotNull(message = "Năm không được để trống")
    @Column(name = "nam", nullable = false)
    private Integer nam;

    @NotNull(message = "Số tiền không được để trống")
    @Positive(message = "Số tiền phải lớn hơn 0")
    @Column(name = "so_tien", nullable = false)
    private Double soTien;

    @Column(name = "ngay_tao")
    private LocalDate ngayTao;

    // CHUA_DONG hoặc DA_DONG
    @Column(name = "trang_thai_thanh_toan", nullable = false)
    private String trangThaiThanhToan = "CHUA_DONG";
}

