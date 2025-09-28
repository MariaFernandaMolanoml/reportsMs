package com.example.reports.infrastructure.entrypoints.handler;

import com.example.reports.domain.api.IBootcampReportServicePort;
import com.example.reports.domain.enums.Message;
import com.example.reports.domain.exceptions.DomainException;
import com.example.reports.domain.model.BootcampReport;
import com.example.reports.infrastructure.entrypoints.dto.BootcampReportRequest;
import com.example.reports.infrastructure.entrypoints.dto.BootcampUserReportRequest;
import com.example.reports.infrastructure.entrypoints.mapper.BootcampReportRequestMapper;
import com.example.reports.infrastructure.entrypoints.mapper.BootcampUserReportRequestMapper;
import com.example.reports.infrastructure.entrypoints.util.ApiResponse;
import com.example.reports.infrastructure.entrypoints.util.ErrorDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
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
    public Mono<ServerResponse> getMostPopularBootcamp(ServerRequest request) {
        return servicePort.getMostPopularBootcamp()
                .flatMap(bootcamp -> ServerResponse.ok().bodyValue(bootcamp))
                .switchIfEmpty(buildErrorResponse(
                        HttpStatus.NOT_FOUND,
                        Message.NOT_FOUND,
                        List.of(ErrorDTO.builder()
                                .code("BOOTCAMP_NOT_FOUND")
                                .message("No se encontró bootcamp popular")
                                .build())
                ))
                .doOnError(ex -> log.error("Error obteniendo bootcamp más popular", ex))
                .onErrorResume(DomainException.class, ex -> buildErrorResponse(
                        HttpStatus.BAD_REQUEST,
                        Message.INVALID_PARAMETERS,
                        List.of(ErrorDTO.builder()
                                .code(ex.getTechnicalMessage().getCode())
                                .message(ex.getTechnicalMessage().getMessage())
                                .build())
                ))
                .onErrorResume(ex -> buildErrorResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        Message.INTERNAL_ERROR,
                        List.of(ErrorDTO.builder()
                                .code(Message.INTERNAL_ERROR.getCode())
                                .message(Message.INTERNAL_ERROR.getMessage())
                                .build())
                ));
    }

    private Mono<ServerResponse> buildErrorResponse(HttpStatus status, Message error, List<ErrorDTO> errors) {
        ApiResponse apiErrorResponse = ApiResponse.builder()
                .code(error.getCode())
                .message(error.getMessage())
                .errors(errors)
                .date(Instant.now().toString())
                .build();
        return ServerResponse.status(status).bodyValue(apiErrorResponse);
    }

}
