package com.autodoc.analyzer;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.autodoc.model.ClassifiedFile;
import com.autodoc.scanner.FileClassifier;
import com.autodoc.scanner.FileType;
import com.autodoc.scanner.ProjectScanner;
public class ProjectAnalyzer {
        private final ProjectScanner scanner;
    private final FileClassifier classifier;

    public ProjectAnalyzer() {
        this.scanner = new ProjectScanner();
        this.classifier = new FileClassifier();
    }
    public List<ClassifiedFile> analyzeProject(Path projectPath) throws IOException {

    List<Path> files = scanner.discoverFiles(projectPath);

    List<ClassifiedFile> classifiedFiles = new ArrayList<>();

    for (Path file : files) {

        FileType fileType = classifier.classify(file);

        ClassifiedFile classifiedFile = new ClassifiedFile(file, fileType);

        classifiedFiles.add(classifiedFile);
    }

    return classifiedFiles;
}
}
