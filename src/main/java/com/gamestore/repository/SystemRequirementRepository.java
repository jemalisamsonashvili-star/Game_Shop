package com.gamestore.repository;

import com.gamestore.entity.SystemRequirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemRequirementRepository extends JpaRepository<SystemRequirement, Long> {
    List<SystemRequirement> findByGameId(Long gameId);
}
