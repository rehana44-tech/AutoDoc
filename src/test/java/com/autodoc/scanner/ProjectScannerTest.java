package com.autodoc.scanner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ProjectScannerTest {

    @TempDir
    Path tempDir;

    private final ProjectScanner scanner = new ProjectScanner();

    @Test
    void shouldReturnTrueForExistingDirectory() {

        boolean result = scanner.isValidProjectDirectory(tempDir);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForExistingFile() throws IOException {

        Path file = Files.createFile(tempDir.resolve("notes.txt"));

        boolean result = scanner.isValidProjectDirectory(file);

        assertFalse(result);
    }

    @Test
    void shouldReturnFalseForNonexistentDirectory() {

        Path missingPath = tempDir.resolve("missing");

        boolean result = scanner.isValidProjectDirectory(missingPath);

        assertFalse(result);
    }

    @Test
    void shouldReturnFalseForNullPath() {

        boolean result = scanner.isValidProjectDirectory(null);

        assertFalse(result);
    }
}
