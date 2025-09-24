package com.example.reports.application;

import com.example.reports.domain.api.IBootcampReportServicePort;
import com.example.reports.domain.spi.IBootcampReportPersistencePort;
import com.example.reports.domain.usecase.BootcampReportUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

    @Bean
    public IBootcampReportServicePort bootcampReportService(IBootcampReportPersistencePort persistencePort) {
        return new BootcampReportUseCase(persistencePort);
    }
}
