package com.example.chungcumanager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tai_khoan")
public class TaiKhoan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "username", unique = true, nullable = false)
    private String username;

    // Nullable vì OAuth2 user không có password
    @Column(name = "password")
    private String password;

    // ADMIN hoặc RESIDENT
    @Column(name = "role", nullable = false)
    private String role;

    @ManyToOne
    @JoinColumn(name = "can_ho_id")
    private CanHo canHo;
}

