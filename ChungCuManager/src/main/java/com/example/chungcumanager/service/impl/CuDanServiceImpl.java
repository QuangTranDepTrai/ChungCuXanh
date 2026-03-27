package com.example.chungcumanager.service.impl;

import com.example.chungcumanager.entity.CuDan;
import com.example.chungcumanager.repository.CuDanRepository;
import com.example.chungcumanager.service.CuDanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CuDanServiceImpl implements CuDanService {

    private final CuDanRepository cuDanRepository;

    @Override public List<CuDan> findAll() { return cuDanRepository.findAll(); }
    @Override public Optional<CuDan> findById(Integer id) { return cuDanRepository.findById(id); }
    @Override public CuDan save(CuDan cuDan) { return cuDanRepository.save(cuDan); }
    @Override public void deleteById(Integer id) { cuDanRepository.deleteById(id); }
    @Override public List<CuDan> findByCanHoId(Integer canHoId) { return cuDanRepository.findByCanHoId(canHoId); }
}
