package com.example.product_catalog_api.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileUtilTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSaveFileSuccessfully() throws Exception {

        MockMultipartFile file = new MockMultipartFile(
                "image",
                "iphone.jpg",
                "image/jpeg",
                "Hello".getBytes()
        );

        String savedFile = FileUtil.saveFile(tempDir.toString(), file);

        assertNotNull(savedFile);

        assertTrue(Files.exists(Path.of(savedFile)));
    }

    @Test
    void shouldThrowExceptionForEmptyFile() {

        MockMultipartFile file = new MockMultipartFile(
                "image",
                "",
                "image/jpeg",
                new byte[0]
        );

        assertThrows(IllegalArgumentException.class,
                () -> FileUtil.saveFile(tempDir.toString(), file));
    }

    @Test
    void shouldThrowExceptionForInvalidExtension() {

        MockMultipartFile file = new MockMultipartFile(
                "image",
                "sample.pdf",
                "application/pdf",
                "Hello".getBytes()
        );

        assertThrows(IllegalArgumentException.class,
                () -> FileUtil.saveFile(tempDir.toString(), file));
    }

    @Test
    void shouldReturnFileExtension() {

        String extension = FileUtil.getFileExtension("iphone.jpg");

        assertEquals("jpg", extension);
    }

    @Test
    void shouldReturnEmptyExtension() {

        String extension = FileUtil.getFileExtension("iphone");

        assertEquals("", extension);
    }
}