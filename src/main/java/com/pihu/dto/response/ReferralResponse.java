package com.pihu.dto.response;

import com.pihu.enums.ReferralStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data @Builder
public class ReferralResponse {
    private UUID id;
    private String employeeName;
    private String designation;
    private String linkedinUrl;
    private Integer mutualConnections;
    private ReferralStatus status;
    private String company;
    private String jobTitle;
}
