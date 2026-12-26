package com.autodoc.scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
public class ProjectScanner {
    public boolean isValidProjectDirectory(Path projectPath){
       if(projectPath==null){
        return false;
       }
       return Files.exists(projectPath)&&Files.isDirectory(projectPath);
    }
    public List<Path> discoverFiles(Path projectPath) throws IOException {

    if (!isValidProjectDirectory(projectPath)) {
        throw new IllegalArgumentException("Invalid project directory");
    }

    try (Stream<Path> paths = Files.walk(projectPath)) {

        return paths
                .filter(Files::isRegularFile)
                .toList();
    }
}
}
