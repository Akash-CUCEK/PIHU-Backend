package com.pihu.repository;

import com.pihu.entity.Application;
import com.pihu.enums.JobStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, UUID> {
    Optional<Application> findByUserIdAndJobId(UUID userId, UUID jobId);
    boolean existsByUserIdAndJobId(UUID userId, UUID jobId);

    Page<Application> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    Page<Application> findByUserIdAndStatusOrderByMatchScoreDesc(
            UUID userId, JobStatus status, Pageable pageable);

    @Query("""
        SELECT a FROM Application a
        WHERE a.user.id = :userId
        AND a.matchScore >= :threshold
        ORDER BY a.matchScore DESC
        """)
    Page<Application> findMatchedJobs(@Param("userId") UUID userId,
                                      @Param("threshold") int threshold,
                                      Pageable pageable);

    @Query("""
        SELECT a FROM Application a
        WHERE a.status = 'WAITING'
        AND a.autoApplyScheduledAt <= :now
        AND a.user.autoApplyEnabled = true
        """)
    List<Application> findDueForAutoApply(@Param("now") Instant now);

    @Query("""
        SELECT a.status, COUNT(a) FROM Application a
        WHERE a.user.id = :userId
        GROUP BY a.status
        """)
    List<Object[]> countByStatusForUser(@Param("userId") UUID userId);

    long countByUserIdAndStatus(UUID userId, JobStatus status);
}
