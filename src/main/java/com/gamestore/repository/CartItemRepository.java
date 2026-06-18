package com.gamestore.repository;

import com.gamestore.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartIdAndGameId(Long cartId, Long gameId);
    Optional<CartItem> findByCartIdAndDlcId(Long cartId, Long dlcId);
}
