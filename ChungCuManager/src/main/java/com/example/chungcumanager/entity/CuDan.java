package com.example.chungcumanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "cu_dan")
public class CuDan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Họ tên không được để trống")
    @Column(name = "ho_ten", nullable = false)
    private String hoTen;

    @NotBlank(message = "CCCD không được để trống")
    @Column(name = "cccd", unique = true, nullable = false)
    private String cccd;

    @Column(name = "sdt")
    private String sdt;

    @Column(name = "email")
    private String email;

    @ManyToOne
    @JoinColumn(name = "can_ho_id")
    private CanHo canHo;
}

