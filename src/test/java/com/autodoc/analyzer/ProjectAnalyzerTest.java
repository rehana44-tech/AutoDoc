package com.autodoc.analyzer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.autodoc.model.ClassifiedFile;
import com.autodoc.scanner.FileType;
 class ProjectAnalyzerTest {
      @TempDir
    Path tempDir;
    @Test
void shouldAnalyzeAndClassifyProjectFiles() throws IOException {

    Files.createFile(tempDir.resolve("Main.java"));
    Files.createFile(tempDir.resolve("Student.py"));
    Files.createFile(tempDir.resolve("README.md"));

    ProjectAnalyzer analyzer = new ProjectAnalyzer();

    List<ClassifiedFile> results = analyzer.analyzeProject(tempDir);

    assertEquals(3, results.size());

    assertTrue(results.stream().anyMatch(file -> file.getFileType() == FileType.JAVA));

    assertTrue(results.stream().anyMatch(file -> file.getFileType() == FileType.PYTHON));

    assertTrue(results.stream().anyMatch(file -> file.getFileType() == FileType.DOCUMENTATION));
}
}
