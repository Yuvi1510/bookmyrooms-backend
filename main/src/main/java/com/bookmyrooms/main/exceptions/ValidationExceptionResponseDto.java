package com.bookmyrooms.main.exceptions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
public class ValidationExceptionResponseDto {
    private int statusCode;
    private String name;
    private String message;
    private String path;
    private Instant timestamp;
    private Map<String, String> fieldErrors;

    public ValidationExceptionResponseDto(HttpStatus status, String path, Map<String, String> fieldErrors){
        this.statusCode = status.value();
        this.name = status.getReasonPhrase();
        this.message = "Validation Error";
        this.path = path;
        this.timestamp = Instant.now();
        this.fieldErrors = fieldErrors;
    }
}
