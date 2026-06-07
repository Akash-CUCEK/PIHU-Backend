package com.pihu.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data @Builder
public class DashboardResponse {
    private Map<String, Long> statusCounts;
    private List<JobResponse> newJobs;
    private List<JobResponse> highMatchJobs;
    private List<ApplicationResponse> recentApplications;
    private List<ReferralResponse> availableReferrals;
    private Long unreadNotifications;
    private DashboardStats stats;

    @Data @Builder
    public static class DashboardStats {
        private Long totalApplications;
        private Long appliedThisWeek;
        private Double averageMatchScore;
        private Long interviewsScheduled;
        private Long offersReceived;
    }
}
