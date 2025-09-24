package com.example.reports.infrastructure.entrypoints.mapper;

import com.example.reports.domain.model.BootcampReport;
import com.example.reports.infrastructure.entrypoints.dto.BootcampReportRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BootcampReportRequestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "launchDate", target = "launchDate")
    @Mapping(source = "durationInDays", target = "durationInDays")
    @Mapping(source = "capabilities", target = "capabilities")
    @Mapping(source = "technologies", target = "technologies")
    @Mapping(target = "createdAt", ignore = true)
    BootcampReport toModel(BootcampReportRequest dto);


    BootcampReportRequest toDto(BootcampReport model);
}
