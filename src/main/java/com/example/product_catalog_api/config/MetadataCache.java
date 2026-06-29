package com.example.product_catalog_api.config;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Component
@Scope("prototype") // Requirement: Prototype scope
public class MetadataCache {

    private final Map<String, Object> internalCache = new HashMap<>();
    private final LocalDateTime creationTime;

    public MetadataCache() {
        this.creationTime = LocalDateTime.now();
    }

    public void put(String key, Object value) {
        internalCache.put(key, value);
    }

    public Object get(String key) {
        return internalCache.get(key);
    }

    public LocalDateTime getCreationTime() {
        return this.creationTime;
    }
}