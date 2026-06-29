package com.example.product_catalog_api.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Force strict matching to prevent categoryId from mapping to Product.id
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setAmbiguityIgnored(true);

        return modelMapper;
    }

    @Bean
    @Profile("dev")
    public String developmentLogNotifier() {
        System.out.println(">>> Development profile active! Initializing dev-only system logging helper.");
        return "DevProfileActiveNotifierInitialized";
    }
}