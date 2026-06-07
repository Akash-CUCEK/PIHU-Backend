package com.pihu.repository;

import com.pihu.entity.Job;
import com.pihu.enums.JobSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JobRepository extends JpaRepository<Job, UUID> {
    Optional<Job> findByExternalIdAndSource(String externalId, JobSource source);

    Page<Job> findByIsActiveTrueOrderByCreatedAtDesc(Pageable pageable);

    @Query("""
        SELECT j FROM Job j
        WHERE j.isActive = true
        AND (:keyword IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
             OR LOWER(j.company) LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
        ORDER BY j.createdAt DESC
        """)
    Page<Job> searchJobs(@Param("keyword") String keyword,
                         @Param("location") String location,
                         Pageable pageable);

    boolean existsByExternalIdAndSource(String externalId, JobSource source);
}
