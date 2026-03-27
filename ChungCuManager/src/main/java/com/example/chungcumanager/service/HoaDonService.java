package com.example.chungcumanager.service;

import com.example.chungcumanager.entity.HoaDon;

import java.util.List;
import java.util.Optional;

public interface HoaDonService {
    List<HoaDon> findAll();
    Optional<HoaDon> findById(Integer id);
    HoaDon save(HoaDon hoaDon);
    void deleteById(Integer id);
    List<HoaDon> findByCanHoId(Integer canHoId);
    boolean existsByCanHoIdAndThangAndNam(Integer canHoId, Integer thang, Integer nam);
    long countChuaDong();
}
