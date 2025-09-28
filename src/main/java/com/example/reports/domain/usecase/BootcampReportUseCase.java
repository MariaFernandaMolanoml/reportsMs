package com.example.reports.domain.usecase;

import com.example.reports.domain.api.IBootcampReportServicePort;
import com.example.reports.domain.enums.Message;
import com.example.reports.domain.exceptions.DomainException;
import com.example.reports.domain.model.BootcampReport;
import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.domain.spi.IBootcampReportPersistencePort;
import com.example.reports.infrastructure.entrypoints.dto.BootcampMostPopularResponse;
import com.example.reports.infrastructure.entrypoints.dto.UserInfo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    @Override
    public Mono<BootcampMostPopularResponse> getMostPopularBootcamp() {
        return persistencePort.getAllBootcampUsers()
                .collectList()
                .flatMap(users -> {
                    if (users.isEmpty()) {
                        return Mono.error(new DomainException(Message.NOT_FOUND_BOOTCAMP_REPORT));
                    }

                    Map<String, List<BootcampUserReport>> usersByBootcampId = users.stream()
                            .collect(Collectors.groupingBy(BootcampUserReport::getBootcampId));

                    Map.Entry<String, List<BootcampUserReport>> mostPopularEntry = usersByBootcampId.entrySet()
                            .stream()
                            .max(Comparator.comparingInt(e -> e.getValue().size()))
                            .get();

                    List<BootcampUserReport> bootcampUsers = mostPopularEntry.getValue();
                    String bootcampName = bootcampUsers.get(0).getNameBootcamp();

                    System.out.println("Bootcamp name from users: " + bootcampName);

                    return persistencePort.getAllBootcamps()
                            .doOnNext(b -> System.out.println("Bootcamp in DB: " + b.getName()))
                            .filter(b -> b.getName().equalsIgnoreCase(bootcampName))
                            .next()
                            .switchIfEmpty(Mono.error(new DomainException(Message.NOT_FOUND_BOOTCAMP_REPORT)))
                            .map(bootcamp -> BootcampMostPopularResponse.builder()
                                    .id(bootcamp.getId())
                                    .name(bootcamp.getName())
                                    .description(bootcamp.getDescription())
                                    .launchDate(bootcamp.getLaunchDate())
                                    .durationInDays(bootcamp.getDurationInDays())
                                    .capabilities(bootcamp.getCapabilities())
                                    .technologies(bootcamp.getTechnologies())
                                    .usersCount(bootcampUsers.size())
                                    .users(bootcampUsers.stream()
                                            .map(u -> new UserInfo(u.getNameUser(), u.getEmailUser()))
                                            .toList())
                                    .createdAt(bootcamp.getCreatedAt())
                                    .build());
                });
    }
}
