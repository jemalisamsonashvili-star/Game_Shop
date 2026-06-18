package com.gamestore.repository;

import com.gamestore.entity.Dlc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DlcRepository extends JpaRepository<Dlc, Long> {
    List<Dlc> findByBaseGameIdAndIsActiveTrue(Long gameId);
}
