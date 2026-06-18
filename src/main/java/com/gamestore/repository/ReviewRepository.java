package com.gamestore.repository;

import com.gamestore.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Page<Review> findByGameId(Long gameId, Pageable pageable);
    Optional<Review> findByUserIdAndGameId(Long userId, Long gameId);
    boolean existsByUserIdAndGameId(Long userId, Long gameId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.game.id = :gameId")
    Double calculateAverageRating(@Param("gameId") Long gameId);

    @Query("SELECT COUNT(r) FROM Review r WHERE r.game.id = :gameId")
    Long countByGameId(@Param("gameId") Long gameId);
}
