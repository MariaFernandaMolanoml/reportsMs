package com.example.reports.infrastructure.entrypoints.mapper;

import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.infrastructure.entrypoints.dto.BootcampUserReportRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BootcampUserReportRequestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    BootcampUserReport toModel(BootcampUserReportRequest dto);

    BootcampUserReportRequest toDto(BootcampUserReport model);
}

