package com.example.chungcumanager.repository;

import com.example.chungcumanager.entity.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HoaDonRepository extends JpaRepository<HoaDon, Integer> {
    List<HoaDon> findByCanHoId(Integer canHoId);
    boolean existsByCanHoIdAndThangAndNam(Integer canHoId, Integer thang, Integer nam);
    long countByTrangThaiThanhToan(String trangThai);
}
