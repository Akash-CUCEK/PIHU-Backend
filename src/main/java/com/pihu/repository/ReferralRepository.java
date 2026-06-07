package com.pihu.repository;

import com.pihu.entity.Referral;
import com.pihu.enums.ReferralStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReferralRepository extends JpaRepository<Referral, UUID> {
    List<Referral> findByApplicationId(UUID applicationId);
    List<Referral> findByJobId(UUID jobId);
    List<Referral> findByApplicationIdAndStatus(UUID applicationId, ReferralStatus status);

    List<Referral> findByApplication_User_IdOrderByMutualConnectionsDesc(UUID userId);
}
