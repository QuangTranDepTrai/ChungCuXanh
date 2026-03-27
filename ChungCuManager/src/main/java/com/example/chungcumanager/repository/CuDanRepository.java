package com.example.chungcumanager.repository;

import com.example.chungcumanager.entity.CuDan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CuDanRepository extends JpaRepository<CuDan, Integer> {
    List<CuDan> findByCanHoId(Integer canHoId);
}
