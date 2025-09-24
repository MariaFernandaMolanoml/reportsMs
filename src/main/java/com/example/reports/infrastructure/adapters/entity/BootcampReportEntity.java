package com.example.reports.infrastructure.adapters.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "bootcamps_reports")
public class BootcampReportEntity {
    @Id
    private String id;
    private String name;
    private String description;
    private String launchDate;
    private Integer durationInDays;
    private List<String> capabilities;
    private List<String> technologies;
    private Instant createdAt;
}