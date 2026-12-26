package com.autodoc.scanner;
import java.nio.file.Path;
public class FileClassifier {
     public FileType classify(Path filePath) {

        String fileName = filePath.getFileName().toString();

        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex == -1) {
            return FileType.OTHER;
        }

        String extension = fileName.substring(dotIndex + 1).toLowerCase();

        switch (extension) {
            case "java":
                return FileType.JAVA;

            case "py":
                return FileType.PYTHON;

            case "cs":
                return FileType.CSHARP;

            case "js":
                return FileType.JAVASCRIPT;

            case "ts":
                return FileType.TYPESCRIPT;

            case "html":
                return FileType.HTML;

            case "css":
                return FileType.CSS;

            case "md", "txt":
                return FileType.DOCUMENTATION;

            case "xml", "json", "yaml", "yml", "properties":
                return FileType.CONFIGURATION;

            case "png", "jpg", "jpeg", "gif", "svg":
                return FileType.IMAGE;

            default:
                return FileType.OTHER;
        }
    }
}
