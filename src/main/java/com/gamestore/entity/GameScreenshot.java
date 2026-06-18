package com.gamestore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "game_screenshots")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameScreenshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @Column(name = "image_url", nullable = false)
    private String imageUrl;

    @Column(name = "sort_order")
    @Builder.Default
    private Integer sortOrder = 0;
}
