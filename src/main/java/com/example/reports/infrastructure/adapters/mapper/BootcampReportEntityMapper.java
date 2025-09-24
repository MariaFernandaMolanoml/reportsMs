package com.example.reports.infrastructure.adapters.mapper;

import com.example.reports.domain.model.BootcampReport;
import com.example.reports.infrastructure.adapters.entity.BootcampReportEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BootcampReportEntityMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "launchDate", target = "launchDate")
    @Mapping(source = "durationInDays", target = "durationInDays")
    @Mapping(source = "capabilities", target = "capabilities")
    @Mapping(source = "technologies", target = "technologies")
    @Mapping(source = "createdAt", target = "createdAt")
    BootcampReport toModel(BootcampReportEntity entity);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "launchDate", target = "launchDate")
    @Mapping(source = "durationInDays", target = "durationInDays")
    @Mapping(source = "capabilities", target = "capabilities")
    @Mapping(source = "technologies", target = "technologies")
    @Mapping(source = "createdAt", target = "createdAt")
    BootcampReportEntity toEntity(BootcampReport model);
}