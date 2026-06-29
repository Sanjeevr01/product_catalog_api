package com.example.product_catalog_api.util;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CSVHelperTest {

    @Test
    void shouldConvertDataToCSV() throws Exception {

        List<String> headers = Arrays.asList("Id", "Name");

        List<List<String>> rows = Arrays.asList(
                Arrays.asList("1", "Apple"),
                Arrays.asList("2", "iPhone")
        );

        ByteArrayInputStream inputStream = CSVHelper.dataToCSV(headers, rows);

        String csv = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

        assertTrue(csv.contains("Id,Name"));
        assertTrue(csv.contains("1,Apple"));
        assertTrue(csv.contains("2,iPhone"));
    }

    @Test
    void shouldHandleNullHeaders() throws Exception {

        ByteArrayInputStream inputStream =
                CSVHelper.dataToCSV(null, null);

        String csv = new String(inputStream.readAllBytes());

        assertEquals("", csv);
    }

    @Test
    void shouldEscapeCommaAndQuotes() throws Exception {

        List<String> headers = List.of("Name");

        List<List<String>> rows = List.of(
                List.of("Apple,\"iPhone\"")
        );

        ByteArrayInputStream inputStream =
                CSVHelper.dataToCSV(headers, rows);

        String csv = new String(inputStream.readAllBytes());

        assertTrue(csv.contains("\"Apple,\"\"iPhone\"\"\""));
    }
}