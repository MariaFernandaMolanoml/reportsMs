package com.example.reports.domain.exceptions;

import com.example.reports.domain.enums.Message;
import lombok.Getter;

@Getter
public class DomainException extends ProcessorException {
    public DomainException(Message technicalMessage) {
        super(technicalMessage.getMessage(), technicalMessage);
    }
}