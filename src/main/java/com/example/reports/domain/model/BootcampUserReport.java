package com.example.reports.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "bootcamp_user_reports")
public class BootcampUserReport {
    @Id
    private String id;

    private String userId;
    private String nameUser;
    private String emailUser;

    private String bootcampId;
    private String nameBootcamp;

    private Instant createdAt;
}