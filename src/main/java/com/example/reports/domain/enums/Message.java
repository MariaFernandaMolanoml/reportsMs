package com.example.reports.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Message {
    INTERNAL_ERROR("500", "Error interno del servidor", ""),
    REPORT_CREATED("201", "Bootcamp creado exitosamente", ""),
    INVALID_PARAMETERS("400", "Parametros invalidos", ""),
    NOT_FOUND("404", "No se encontro un reporte", ""),
    NOT_FOUND_USER_REPORT("404", "No se encontro un reporte de usuarios", ""),
    NOT_FOUND_BOOTCAMP_REPORT("404", "No se encontro un reporte bootcamp", "");
    private final String code;
    private final String message;
    private final String param;
}
