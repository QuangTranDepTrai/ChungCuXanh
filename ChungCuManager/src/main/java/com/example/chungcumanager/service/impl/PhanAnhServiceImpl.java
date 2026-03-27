package com.example.chungcumanager.service.impl;

import com.example.chungcumanager.entity.PhanAnh;
import com.example.chungcumanager.repository.PhanAnhRepository;
import com.example.chungcumanager.service.PhanAnhService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PhanAnhServiceImpl implements PhanAnhService {

    private final PhanAnhRepository phanAnhRepository;

    @Override public List<PhanAnh> findAll() { return phanAnhRepository.findAll(); }
    @Override public Optional<PhanAnh> findById(Integer id) { return phanAnhRepository.findById(id); }
    @Override public PhanAnh save(PhanAnh phanAnh) { return phanAnhRepository.save(phanAnh); }
    @Override public void deleteById(Integer id) { phanAnhRepository.deleteById(id); }
    @Override public List<PhanAnh> findByCanHoId(Integer canHoId) { return phanAnhRepository.findByCanHoId(canHoId); }
    @Override public long countChuaXuLy() { return phanAnhRepository.countByTrangThaiXuLy("Chưa xử lý"); }
}
