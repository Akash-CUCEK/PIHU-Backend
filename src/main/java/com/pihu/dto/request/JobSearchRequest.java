package com.pihu.dto.request;

import lombok.Data;

@Data
public class JobSearchRequest {
    private String keyword;
    private String location;
    private String source;
    private Integer minMatchScore;
    private int page = 0;
    private int size = 20;
}
