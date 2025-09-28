package com.example.reports.infrastructure.entrypoints;

import com.example.reports.infrastructure.entrypoints.dto.BootcampReportRequest;
import com.example.reports.infrastructure.entrypoints.dto.BootcampUserReportRequest;
import com.example.reports.infrastructure.entrypoints.handler.BootcampReportHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/reports/bootcamps",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "saveReport",
                            summary = "Guardar reporte de bootcamp",
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = BootcampReportRequest.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Reporte guardado"),
                                    @ApiResponse(responseCode = "400", description = "Error de validación"),
                                    @ApiResponse(responseCode = "500", description = "Error interno")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/reports/bootcamp-users",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "saveUserReport",
                            summary = "Guardar reporte de usuarios de bootcamp",
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = BootcampUserReportRequest.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Reporte de usuario guardado"),
                                    @ApiResponse(responseCode = "400", description = "Error de validación"),
                                    @ApiResponse(responseCode = "500", description = "Error interno")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/metrics/bootcamps/popular",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getMostPopularBootcamp",
                            summary = "Obtener bootcamp más popular",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Bootcamp popular encontrado"),
                                    @ApiResponse(responseCode = "404", description = "Bootcamp no encontrado"),
                                    @ApiResponse(responseCode = "500", description = "Error interno")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> bootcampReportRoutes(BootcampReportHandler handler) {
        return route(POST("/reports/bootcamps"), handler::saveReport)
                .andRoute(POST("/reports/bootcamp-users"), handler::saveUserReport)
                .andRoute(GET("/metrics/bootcamps/popular"), handler::getMostPopularBootcamp);
    }
}
