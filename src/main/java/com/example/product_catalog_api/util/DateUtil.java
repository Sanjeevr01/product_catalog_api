package com.example.product_catalog_api.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private static final String DEFAULT_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String FILE_SAFE_FORMAT = "yyyy-MM-dd_HH-mm-ss";

    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return dateTime.format(DateTimeFormatter.ofPattern(DEFAULT_FORMAT));
    }

    /**
     * Generates a timestamp suitable for naming files (no colons or spaces).
     */
    public static String getFileSafeTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(FILE_SAFE_FORMAT));
    }
}