package com.example.chungcumanager.service;

import com.example.chungcumanager.entity.CuDan;

import java.util.List;
import java.util.Optional;

public interface CuDanService {
    List<CuDan> findAll();
    Optional<CuDan> findById(Integer id);
    CuDan save(CuDan cuDan);
    void deleteById(Integer id);
    List<CuDan> findByCanHoId(Integer canHoId);
}
