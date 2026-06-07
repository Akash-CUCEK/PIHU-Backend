package com.pihu.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "skills",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "skill_name"}))
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Skill {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private com.pihu.entity.User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id")
    private com.pihu.entity.Resume resume;

    @Column(name = "skill_name", nullable = false)
    private String skillName;

    private String category;

    @Column(name = "proficiency_level")
    private String proficiencyLevel;

    @Column(name = "years_of_experience")
    private BigDecimal yearsOfExperience;

    @Column(name = "is_primary")
    @Builder.Default
    private Boolean isPrimary = false;

    @Builder.Default
    private String source = "RESUME";

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;
}
