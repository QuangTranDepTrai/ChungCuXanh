package com.example.chungcumanager.service.impl;

import com.example.chungcumanager.entity.ThongBao;
import com.example.chungcumanager.repository.ThongBaoRepository;
import com.example.chungcumanager.service.ThongBaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ThongBaoServiceImpl implements ThongBaoService {

    private final ThongBaoRepository thongBaoRepository;

    @Override public List<ThongBao> findAll() { return thongBaoRepository.findAllByOrderByNgayDangDesc(); }
    @Override public Optional<ThongBao> findById(Integer id) { return thongBaoRepository.findById(id); }
    @Override public ThongBao save(ThongBao thongBao) { return thongBaoRepository.save(thongBao); }
    @Override public void deleteById(Integer id) { thongBaoRepository.deleteById(id); }
}
