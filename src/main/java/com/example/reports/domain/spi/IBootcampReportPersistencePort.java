package com.example.reports.domain.spi;

import com.example.reports.domain.model.BootcampReport;
import com.example.reports.domain.model.BootcampUserReport;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IBootcampReportPersistencePort {
    Mono<BootcampReport> saveBootcampReport(BootcampReport report);
    Mono<BootcampUserReport> saveBootcampUserReport(BootcampUserReport report);
    Flux<BootcampReport> getAllBootcamps();
    Flux<BootcampUserReport> getAllBootcampUsers();
}