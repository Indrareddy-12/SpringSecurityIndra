package com.example.SecurityProjectIndra.dto;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class ErrorResponseDto {
    private String errorType;
    private int statusCode;
    private String urlPath;
    private String message;

    public ErrorResponseDto(String errorType, int statusCode, String urlPath, String message) {
        this.errorType = errorType;
        this.statusCode = statusCode;
        this.urlPath = urlPath;
        this.message = message;
    }
}
