package com.example.reports.infrastructure.adapters;

import com.example.reports.domain.model.BootcampReport;
import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.domain.spi.IBootcampReportPersistencePort;
import com.example.reports.infrastructure.adapters.mapper.BootcampReportEntityMapper;
import com.example.reports.infrastructure.adapters.mapper.BootcampUserReportEntityMapper;
import com.example.reports.infrastructure.adapters.repository.BootcampReportRepository;
import com.example.reports.infrastructure.adapters.repository.BootcampUserReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class ReportPersistenceAdapter implements IBootcampReportPersistencePort {

    private final BootcampReportRepository bootcampReportRepository;
    private final BootcampUserReportRepository bootcampUserReportRepository;
    private final BootcampReportEntityMapper bootcampReportEntityMapper;
    private final BootcampUserReportEntityMapper bootcampUserReportEntityMapper;
    private final ReactiveMongoTemplate mongoTemplate;

    @Override
    public Mono<BootcampReport> saveBootcampReport(BootcampReport report) {
        if (report.getCreatedAt() == null) {
            report.setCreatedAt(Instant.now());
        }
        return bootcampReportRepository.save(bootcampReportEntityMapper.toEntity(report))
                .map(bootcampReportEntityMapper::toModel);
    }

    @Override
    public Mono<BootcampUserReport> saveBootcampUserReport(BootcampUserReport report) {
        if (report.getCreatedAt() == null) {
            report.setCreatedAt(Instant.now());
        }
        return bootcampUserReportRepository.save(bootcampUserReportEntityMapper.toEntity(report))
                .map(bootcampUserReportEntityMapper::toModel);
    }

    @Override
    public Flux<BootcampReport> getAllBootcamps() {
        return bootcampReportRepository.findAll()
                .map(bootcampReportEntityMapper::toModel);
    }

    @Override
    public Flux<BootcampUserReport> getAllBootcampUsers() {
        return bootcampUserReportRepository.findAll()
                .map(bootcampUserReportEntityMapper::toModel);
    }
}
