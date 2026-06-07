package com.pihu.repository;

import com.pihu.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SkillRepository extends JpaRepository<Skill, UUID> {
    List<Skill> findByUserIdOrderByIsPrimaryDescSkillNameAsc(UUID userId);
    Optional<Skill> findByUserIdAndSkillNameIgnoreCase(UUID userId, String skillName);
    List<Skill> findByUserId(UUID userId);
    void deleteByUserId(UUID userId);

    @Query("SELECT s.skillName FROM Skill s WHERE s.user.id = :userId")
    List<String> findSkillNamesByUserId(UUID userId);
}