package com.example.chungcumanager.repository;

import com.example.chungcumanager.entity.PhanAnh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhanAnhRepository extends JpaRepository<PhanAnh, Integer> {
    List<PhanAnh> findByCanHoId(Integer canHoId);
    long countByTrangThaiXuLy(String trangThai);
}
