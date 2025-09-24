package com.example.reports.infrastructure.adapters.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "bootcamp_user_reports")
public class BootcampUserReportEntity {
    @Id
    private String id;

    private String userId;
    private String nameUser;
    private String emailUser;

    private String bootcampId;
    private String nameBootcamp;

    private Instant createdAt;
}

