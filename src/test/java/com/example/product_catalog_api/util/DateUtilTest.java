package com.example.product_catalog_api.util;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DateUtilTest {

    @Test
    void shouldFormatDateTime() {

        LocalDateTime dateTime =
                LocalDateTime.of(2026, 6, 28, 10, 30, 15);

        String result = DateUtil.formatDateTime(dateTime);

        assertEquals("2026-06-28 10:30:15", result);
    }

    @Test
    void shouldReturnEmptyWhenDateTimeIsNull() {

        String result = DateUtil.formatDateTime(null);

        assertEquals("", result);
    }

    @Test
    void shouldGenerateFileSafeTimestamp() {

        String timestamp = DateUtil.getFileSafeTimestamp();

        assertNotNull(timestamp);

        assertFalse(timestamp.contains(":"));
        assertFalse(timestamp.contains(" "));
    }
}