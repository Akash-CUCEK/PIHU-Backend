package com.pihu.dto.response;

import com.pihu.enums.JobSource;
import com.pihu.enums.JobStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data @Builder
public class JobResponse {
    private UUID id;
    private String title;
    private String company;
    private String location;
    private Boolean isRemote;
    private String description;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String salaryCurrency;
    private String employmentType;
    private Integer experienceMin;
    private Integer experienceMax;
    private String applyUrl;
    private String companyLogoUrl;
    private JobSource source;
    private Instant postedAt;
    private Instant createdAt;

    // From application (when matched)
    private UUID applicationId;
    private Integer matchScore;
    private String matchExplanation;
    private List<String> missingSkills;
    private JobStatus applicationStatus;
    private Boolean referralAvailable;
}
