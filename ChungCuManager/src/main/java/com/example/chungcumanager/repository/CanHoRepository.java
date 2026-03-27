package com.example.chungcumanager.repository;

import com.example.chungcumanager.entity.CanHo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CanHoRepository extends JpaRepository<CanHo, Integer> {
    Optional<CanHo> findByMaCanHo(String maCanHo);
    boolean existsByMaCanHo(String maCanHo);
}
