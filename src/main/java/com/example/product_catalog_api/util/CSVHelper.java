package com.example.product_catalog_api.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.List;

public class CSVHelper {

    /**
     * Converts a raw matrix of string data into a downloadable CSV Byte Stream.
     */
    public static ByteArrayInputStream dataToCSV(List<String> headers, List<List<String>> rows) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             PrintWriter writer = new PrintWriter(out)) {

            // 1. Print Headers
            if (headers != null && !headers.isEmpty()) {
                writer.println(String.join(",", headers));
            }

            // 2. Print Data Rows safely escaping fields
            if (rows != null) {
                for (List<String> row : rows) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < row.size(); i++) {
                        sb.append(escapeSpecialCharacters(row.get(i)));
                        if (i < row.size() - 1) {
                            sb.append(",");
                        }
                    }
                    writer.println(sb.toString());
                }
            }

            writer.flush();
            return new ByteArrayInputStream(out.toByteArray());
        } catch (Exception e) {
            throw new RuntimeException("Failed to export data to CSV string: " + e.getMessage(), e);
        }
    }

    private static String escapeSpecialCharacters(String data) {
        if (data == null) {
            return "";
        }
        String escapedData = data.replaceAll("\\R", " ");
        if (data.contains(",") || data.contains("\"") || data.contains("'")) {
            escapedData = escapedData.replace("\"", "\"\"");
            return "\"" + escapedData + "\"";
        }
        return escapedData;
    }
}