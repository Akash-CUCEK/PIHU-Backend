package com.pihu.dto.response;

import com.pihu.dto.request.JobResponse;
import com.pihu.dto.request.ReferralResponse;
import com.pihu.enums.JobStatus;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data @Builder
public class ApplicationResponse {
    private UUID id;
    private JobResponse job;
    private JobStatus status;
    private Integer matchScore;
    private String matchExplanation;
    private List<String> missingSkills;
    private Instant autoApplyScheduledAt;
    private Instant appliedAt;
    private Instant lastStatusChange;
    private String notes;
    private List<ReferralResponse> referrals;
    private Instant createdAt;
}
