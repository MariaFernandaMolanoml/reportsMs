package com.example.reports.infrastructure.entrypoints.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Reports")
                        .version("1.0")
                        .description("Documentación de la API para generar reportes de bootcamps y usuarios"));
    }
}
