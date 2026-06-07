package com.pihu.entity;

import com.pihu.enums.JobStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "applications",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "job_id"}))
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "job_id", nullable = false)
    private com.pihu.entity.Job job;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id")
    private Resume resume;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private JobStatus status = JobStatus.NEW;

    @Column(name = "match_score")
    private Integer matchScore;

    @Column(name = "match_explanation", columnDefinition = "TEXT")
    private String matchExplanation;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "missing_skills", columnDefinition = "text[]")
    private List<String> missingSkills;

    @Column(name = "auto_apply_scheduled_at")
    private Instant autoApplyScheduledAt;

    @Column(name = "applied_at")
    private Instant appliedAt;

    @Column(name = "last_status_change")
    @Builder.Default
    private Instant lastStatusChange = Instant.now();

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "cover_letter", columnDefinition = "TEXT")
    private String coverLetter;

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<com.pihu.entity.Referral> referrals = new java.util.ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}
