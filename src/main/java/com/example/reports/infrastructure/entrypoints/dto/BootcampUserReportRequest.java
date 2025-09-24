package com.example.reports.infrastructure.entrypoints.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BootcampUserReportRequest {
    private String userId;
    private String nameUser;
    private String emailUser;
    private String bootcampId;
    private String nameBootcamp;
}