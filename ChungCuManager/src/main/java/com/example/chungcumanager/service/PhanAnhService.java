package com.example.chungcumanager.service;

import com.example.chungcumanager.entity.PhanAnh;

import java.util.List;
import java.util.Optional;

public interface PhanAnhService {
    List<PhanAnh> findAll();
    Optional<PhanAnh> findById(Integer id);
    PhanAnh save(PhanAnh phanAnh);
    void deleteById(Integer id);
    List<PhanAnh> findByCanHoId(Integer canHoId);
    long countChuaXuLy();
}
