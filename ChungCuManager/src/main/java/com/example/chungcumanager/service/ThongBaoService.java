package com.example.chungcumanager.service;

import com.example.chungcumanager.entity.ThongBao;

import java.util.List;
import java.util.Optional;

public interface ThongBaoService {
    List<ThongBao> findAll();
    Optional<ThongBao> findById(Integer id);
    ThongBao save(ThongBao thongBao);
    void deleteById(Integer id);
}
