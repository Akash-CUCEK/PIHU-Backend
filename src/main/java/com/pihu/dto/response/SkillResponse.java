package com.pihu.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data @Builder
public class SkillResponse {
    private UUID id;
    private String skillName;
    private String category;
    private String proficiencyLevel;
    private BigDecimal yearsOfExperience;
    private Boolean isPrimary;
}
