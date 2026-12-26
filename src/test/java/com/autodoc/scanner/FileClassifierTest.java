package com.autodoc.scanner;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FileClassifierTest {
    private final FileClassifier classifier = new FileClassifier();
    @Test
void shouldIdentifyJavaFile() {
    FileType result = classifier.classify(Path.of("Main.java"));

    assertEquals(FileType.JAVA, result);
}
@Test
void shouldIdentifyPythonFile() {
    FileType result = classifier.classify(Path.of("script.py"));

    assertEquals(FileType.PYTHON, result);
}
@Test
void shouldIdentifyUppercaseExtension() {
    FileType result = classifier.classify(Path.of("Main.JAVA"));

    assertEquals(FileType.JAVA, result);
}
@Test
void shouldReturnOtherForUnknownExtension() {
    FileType result = classifier.classify(Path.of("unknown.xyz"));

    assertEquals(FileType.OTHER, result);
}
@Test
void shouldReturnOtherForFileWithoutExtension() {
    FileType result = classifier.classify(Path.of("LICENSE"));

    assertEquals(FileType.OTHER, result);
}
}
