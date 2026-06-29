package com.example.product_catalog_api.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "catalog") // Requirement: Externalized config mapping
public class CatalogProperties {

    private String companyName;
    private String currency;
    private String imagePath;
}