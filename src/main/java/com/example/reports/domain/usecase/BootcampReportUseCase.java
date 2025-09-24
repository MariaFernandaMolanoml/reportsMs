package com.example.reports.domain.usecase;

import com.example.reports.domain.api.IBootcampReportServicePort;
import com.example.reports.domain.model.BootcampReport;
import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.domain.spi.IBootcampReportPersistencePort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class BootcampReportUseCase implements IBootcampReportServicePort {

    private final IBootcampReportPersistencePort persistencePort;

    public BootcampReportUseCase(IBootcampReportPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    public Mono<BootcampReport> saveReport(BootcampReport report) {
        return persistencePort.saveBootcampReport(report);
    }

    @Override
    public Mono<Void> saveBootcampUserReport(BootcampUserReport bootcampUserReport) {
        return persistencePort.saveBootcampUserReport(bootcampUserReport).then();
    }

    @Override
    public Flux<BootcampReport> getAllBootcamps() {
        return persistencePort.getAllBootcamps();
    }

    @Override
    public Flux<BootcampUserReport> getAllBootcampUsers() {
        return persistencePort.getAllBootcampUsers();
    }
}
