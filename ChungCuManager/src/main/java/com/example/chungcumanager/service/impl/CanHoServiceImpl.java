package com.example.chungcumanager.service.impl;

import com.example.chungcumanager.entity.CanHo;
import com.example.chungcumanager.repository.CanHoRepository;
import com.example.chungcumanager.service.CanHoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CanHoServiceImpl implements CanHoService {

    private final CanHoRepository canHoRepository;

    @Override public List<CanHo> findAll() { return canHoRepository.findAll(); }
    @Override public Optional<CanHo> findById(Integer id) { return canHoRepository.findById(id); }
    @Override public CanHo save(CanHo canHo) { return canHoRepository.save(canHo); }
    @Override public void deleteById(Integer id) { canHoRepository.deleteById(id); }
    @Override public boolean existsByMaCanHo(String maCanHo) { return canHoRepository.existsByMaCanHo(maCanHo); }
}
