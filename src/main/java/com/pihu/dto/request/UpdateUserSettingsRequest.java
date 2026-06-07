package com.pihu.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class UpdateUserSettingsRequest {
    @Min(0) @Max(100)
    private Integer matchThreshold;
    @Min(1) @Max(168)
    private Integer autoApplyDelayHours;
    private Boolean autoApplyEnabled;
    private String linkedinUrl;
    private String githubUrl;
    private String portfolioUrl;
}
