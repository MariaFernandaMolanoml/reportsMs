package com.example.reports.infrastructure.adapters.mapper;

import com.example.reports.domain.model.BootcampUserReport;
import com.example.reports.infrastructure.adapters.entity.BootcampUserReportEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BootcampUserReportEntityMapper {
    BootcampUserReport toModel(BootcampUserReportEntity entity);
    BootcampUserReportEntity toEntity(BootcampUserReport model);
}
