package com.example.chungcumanager.service.impl;

import com.example.chungcumanager.entity.HoaDon;
import com.example.chungcumanager.repository.HoaDonRepository;
import com.example.chungcumanager.service.HoaDonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HoaDonServiceImpl implements HoaDonService {

    private final HoaDonRepository hoaDonRepository;

    @Override public List<HoaDon> findAll() { return hoaDonRepository.findAll(); }
    @Override public Optional<HoaDon> findById(Integer id) { return hoaDonRepository.findById(id); }
    @Override public HoaDon save(HoaDon hoaDon) { return hoaDonRepository.save(hoaDon); }
    @Override public void deleteById(Integer id) { hoaDonRepository.deleteById(id); }
    @Override public List<HoaDon> findByCanHoId(Integer canHoId) { return hoaDonRepository.findByCanHoId(canHoId); }
    @Override public boolean existsByCanHoIdAndThangAndNam(Integer canHoId, Integer thang, Integer nam) {
        return hoaDonRepository.existsByCanHoIdAndThangAndNam(canHoId, thang, nam);
    }
    @Override public long countChuaDong() { return hoaDonRepository.countByTrangThaiThanhToan("CHUA_DONG"); }
}
