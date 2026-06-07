package com.pihu.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.UUID;

@Data @Builder
public class UserResponse {
    private UUID id;
    private String email;
    private String fullName;
    private String phone;
    private String location;
    private String linkedinUrl;
    private Integer matchThreshold;
    private Integer autoApplyDelayHours;
    private Boolean autoApplyEnabled;
}
