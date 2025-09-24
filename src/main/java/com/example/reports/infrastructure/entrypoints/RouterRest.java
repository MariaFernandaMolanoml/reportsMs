package com.example.reports.infrastructure.entrypoints;

import com.example.reports.infrastructure.entrypoints.handler.BootcampReportHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    public RouterFunction<ServerResponse> bootcampReportRoutes(BootcampReportHandler handler) {
        return route(POST("/reports/bootcamps"), handler::saveReport)
                .andRoute(POST("/reports/bootcamp-users"), handler::saveUserReport);
    }
}