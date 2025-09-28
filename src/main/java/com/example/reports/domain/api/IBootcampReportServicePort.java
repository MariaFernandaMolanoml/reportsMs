package com.example.reports.domain.api;

import com.example.reports.domain.model.BootcampReport;
import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.infrastructure.entrypoints.dto.BootcampMostPopularResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IBootcampReportServicePort {
    Mono<BootcampReport> saveReport(BootcampReport report);
    Mono<Void> saveBootcampUserReport(BootcampUserReport bootcampUserReport);
    Flux<BootcampReport> getAllBootcamps();
    Flux<BootcampUserReport> getAllBootcampUsers();
    Mono<BootcampMostPopularResponse> getMostPopularBootcamp();
}