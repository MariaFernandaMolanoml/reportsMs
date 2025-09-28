package com.example.reports;

import com.example.reports.domain.enums.Message;
import com.example.reports.domain.exceptions.DomainException;
import com.example.reports.domain.model.BootcampReport;
import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.domain.spi.IBootcampReportPersistencePort;
import com.example.reports.domain.usecase.BootcampReportUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BootcampReportUseCaseTest {

    @Mock
    private IBootcampReportPersistencePort persistencePort;

    @InjectMocks
    private BootcampReportUseCase useCase;

    private BootcampReport bootcampReport;
    private BootcampUserReport userReport;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        bootcampReport = BootcampReport.builder()
                .id(UUID.randomUUID().toString())
                .name("Bootcamp Java")
                .description("Desc")
                .launchDate(LocalDate.now().toString())
                .durationInDays(60)
                .capabilities(List.of("Backend"))
                .technologies(List.of("Spring"))
                .createdAt(Instant.now())
                .build();

        userReport = BootcampUserReport.builder()
                .bootcampId(bootcampReport.getId())
                .nameBootcamp("Bootcamp Java")
                .userId(UUID.randomUUID().toString())
                .nameUser("Juan")
                .emailUser("juan@test.com")
                .build();
    }

    @Test
    void saveReport_success() {
        when(persistencePort.saveBootcampReport(any())).thenReturn(Mono.just(bootcampReport));

        StepVerifier.create(useCase.saveReport(bootcampReport))
                .expectNext(bootcampReport)
                .verifyComplete();

        verify(persistencePort).saveBootcampReport(bootcampReport);
    }

    @Test
    void saveBootcampUserReport_success() {
        when(persistencePort.saveBootcampUserReport(any())).thenReturn(Mono.just(userReport));

        StepVerifier.create(useCase.saveBootcampUserReport(userReport))
                .verifyComplete();

        verify(persistencePort).saveBootcampUserReport(userReport);
    }

    @Test
    void getAllBootcamps_success() {
        when(persistencePort.getAllBootcamps()).thenReturn(Flux.just(bootcampReport));

        StepVerifier.create(useCase.getAllBootcamps())
                .expectNext(bootcampReport)
                .verifyComplete();
    }

    @Test
    void getAllBootcampUsers_success() {
        when(persistencePort.getAllBootcampUsers()).thenReturn(Flux.just(userReport));

        StepVerifier.create(useCase.getAllBootcampUsers())
                .expectNext(userReport)
                .verifyComplete();
    }

    @Test
    void getMostPopularBootcamp_success() {
        when(persistencePort.getAllBootcampUsers()).thenReturn(Flux.just(userReport));
        when(persistencePort.getAllBootcamps()).thenReturn(Flux.just(bootcampReport));

        StepVerifier.create(useCase.getMostPopularBootcamp())
                .expectNextMatches(resp ->
                        resp.getName().equals("Bootcamp Java") &&
                                resp.getUsersCount() == 1 &&
                                resp.getUsers().get(0).getEmailUser().equals("juan@test.com") &&
                                resp.getUsers().get(0).getNameUser().equals("Juan")
                )
                .verifyComplete();
    }

    @Test
    void getMostPopularBootcamp_notFoundUsers() {
        when(persistencePort.getAllBootcampUsers()).thenReturn(Flux.empty());

        StepVerifier.create(useCase.getMostPopularBootcamp())
                .expectErrorMatches(ex -> ex instanceof DomainException &&
                        ((DomainException) ex).getMessage().equals(Message.NOT_FOUND_BOOTCAMP_REPORT.getMessage()))
                .verify();
    }

    @Test
    void getMostPopularBootcamp_notFoundBootcamp() {
        when(persistencePort.getAllBootcampUsers()).thenReturn(Flux.just(userReport));
        when(persistencePort.getAllBootcamps()).thenReturn(Flux.empty());

        StepVerifier.create(useCase.getMostPopularBootcamp())
                .expectErrorMatches(ex -> ex instanceof DomainException &&
                        ((DomainException) ex).getMessage().equals(Message.NOT_FOUND_BOOTCAMP_REPORT.getMessage()))
                .verify();
    }
}
