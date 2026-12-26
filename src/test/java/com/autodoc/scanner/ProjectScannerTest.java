package com.autodoc.scanner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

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
    @Test
void shouldDiscoverFilesInNestedDirectories() throws IOException {

    Path nestedFolder = Files.createDirectories(
            tempDir.resolve("src/services")
    );

    Path mainFile = Files.createFile(tempDir.resolve("Main.java"));
    Path serviceFile = Files.createFile(nestedFolder.resolve("Login.java"));

    List<Path> discoveredFiles = scanner.discoverFiles(tempDir);

    assertEquals(2, discoveredFiles.size());
    assertTrue(discoveredFiles.contains(mainFile));
    assertTrue(discoveredFiles.contains(serviceFile));
}

@Test
void shouldReturnEmptyListForEmptyDirectory() throws IOException {

    List<Path> discoveredFiles = scanner.discoverFiles(tempDir);

    assertTrue(discoveredFiles.isEmpty());
}
}
