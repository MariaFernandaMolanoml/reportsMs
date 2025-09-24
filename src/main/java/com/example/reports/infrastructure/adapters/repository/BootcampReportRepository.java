package com.example.reports.infrastructure.adapters.repository;

import com.example.reports.infrastructure.adapters.entity.BootcampReportEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import java.util.UUID;

public interface BootcampReportRepository extends ReactiveCrudRepository<BootcampReportEntity, UUID> {
}
