package com.gamestore.repository;

import com.gamestore.entity.Game;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameRepository extends JpaRepository<Game, Long>, JpaSpecificationExecutor<Game> {
    Optional<Game> findBySlug(String slug);
    boolean existsBySlug(String slug);
    Page<Game> findByIsFeaturedTrueAndIsActiveTrue(Pageable pageable);

    @Query("SELECT g FROM Game g WHERE g.isActive = true AND " +
           "(LOWER(g.title) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           " LOWER(g.shortDescription) LIKE LOWER(CONCAT('%', :q, '%')))")
    Page<Game> searchGames(@Param("q") String query, Pageable pageable);

    @Query("SELECT g FROM Game g JOIN g.developer d WHERE d.id = :devId AND g.isActive = true")
    Page<Game> findByDeveloperId(@Param("devId") Long developerId, Pageable pageable);

    @Query("SELECT g FROM Game g JOIN g.publisher p WHERE p.id = :pubId AND g.isActive = true")
    Page<Game> findByPublisherId(@Param("pubId") Long publisherId, Pageable pageable);

    @Query("SELECT g FROM Game g JOIN g.categories c WHERE c.id = :catId AND g.isActive = true")
    Page<Game> findByCategoryId(@Param("catId") Long categoryId, Pageable pageable);
}
