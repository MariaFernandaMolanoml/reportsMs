package com.example.reports.infrastructure.adapters.repository;

import com.example.reports.infrastructure.adapters.entity.BootcampUserReportEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;

public interface BootcampUserReportRepository extends ReactiveCrudRepository<BootcampUserReportEntity, UUID> {
}