package com.gamestore.repository;

import com.gamestore.entity.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibraryRepository extends JpaRepository<Library, Long> {
    List<Library> findByUserId(Long userId);
    Optional<Library> findByUserIdAndGameId(Long userId, Long gameId);
    Optional<Library> findByUserIdAndDlcId(Long userId, Long dlcId);
    boolean existsByUserIdAndGameId(Long userId, Long gameId);
}
