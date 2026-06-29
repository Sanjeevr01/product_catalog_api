package com.example.product_catalog_api.exception;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JacksonXmlRootElement(localName = "ErrorResponse")
public class ErrorResponse {
    private boolean success;
    private String message;
    private int statusCode;
    private LocalDateTime timestamp;
    private Map<String, String> validationErrors; // Holds field-specific messages like "price: must be greater than zero"
}