package com.gamestore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "system_requirements")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemRequirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "platform_id", nullable = false)
    private Platform platform;

    @Enumerated(EnumType.STRING)
    @Column(name = "requirement_type", nullable = false)
    private RequirementType requirementType;

    @Column(length = 100)
    private String os;

    @Column(length = 200)
    private String processor;

    @Column(name = "memory_gb")
    private Integer memoryGb;

    @Column(length = 200)
    private String graphics;

    @Column(name = "storage_gb")
    private Integer storageGb;

    @Column(name = "additional_notes", length = 255)
    private String additionalNotes;

    public enum RequirementType {
        MINIMUM, RECOMMENDED
    }
}
