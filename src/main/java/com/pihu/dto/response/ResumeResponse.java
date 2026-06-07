package com.pihu.dto.response;
import com.pihu.dto.request.SkillResponse;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data @Builder
public class ResumeResponse {
    private UUID id;
    private String fileName;
    private Long fileSize;
    private Boolean isActive;
    private Instant parsedAt;
    private Instant createdAt;
    private List<SkillResponse> extractedSkills;
}