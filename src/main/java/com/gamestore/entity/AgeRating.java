package com.gamestore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "age_ratings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgeRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String system; // PEGI, ESRB, USK

    @Column(nullable = false, length = 10)
    private String rating; // 18, M, T, E, 12+

    @Column(length = 100)
    private String description;
}
