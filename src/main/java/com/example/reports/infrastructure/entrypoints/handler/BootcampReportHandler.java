package com.example.reports.infrastructure.entrypoints.handler;

import com.example.reports.domain.api.IBootcampReportServicePort;
import com.example.reports.domain.model.BootcampReport;
import com.example.reports.infrastructure.entrypoints.dto.BootcampReportRequest;
import com.example.reports.infrastructure.entrypoints.dto.BootcampUserReportRequest;
import com.example.reports.infrastructure.entrypoints.mapper.BootcampReportRequestMapper;
import com.example.reports.infrastructure.entrypoints.mapper.BootcampUserReportRequestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class BootcampReportHandler {

    private final IBootcampReportServicePort servicePort;
    private final BootcampReportRequestMapper reportMapper;
    private final BootcampUserReportRequestMapper userMapper;

    public Mono<ServerResponse> saveReport(ServerRequest request) {
        return request.bodyToMono(BootcampReportRequest.class)
                .map(dto -> {
                    BootcampReport report = reportMapper.toModel(dto);
                    report.setCreatedAt(Instant.now());
                    return report;
                })
                .flatMap(servicePort::saveReport)
                .map(reportMapper::toDto)
                .flatMap(saved -> ServerResponse.status(HttpStatus.CREATED).bodyValue(saved));
    }

    public Mono<ServerResponse> saveUserReport(ServerRequest request) {
        return request.bodyToMono(BootcampUserReportRequest.class)
                .map(userMapper::toModel)
                .flatMap(servicePort::saveBootcampUserReport)
                .then(ServerResponse.status(HttpStatus.CREATED).build());
    }
}
