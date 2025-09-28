package com.example.reports.infrastructure.entrypoints.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BootcampMostPopularResponse {
    private String id;
    private String name;
    private String description;
    private String launchDate;
    private Integer durationInDays;
    private List<String> capabilities;
    private List<String> technologies;
    private Integer usersCount;
    private List<UserInfo> users;
    private Instant createdAt;
}
