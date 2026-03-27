package com.example.chungcumanager.service;

import com.example.chungcumanager.entity.CanHo;

import java.util.List;
import java.util.Optional;

public interface CanHoService {
    List<CanHo> findAll();
    Optional<CanHo> findById(Integer id);
    CanHo save(CanHo canHo);
    void deleteById(Integer id);
    boolean existsByMaCanHo(String maCanHo);
}
