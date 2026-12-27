package com.autodoc.model;
import java.nio.file.Path;

import com.autodoc.scanner.FileType;
public class ClassifiedFile {
     private final Path path;
    private final FileType fileType;
    public ClassifiedFile(Path path, FileType fileType) {
    this.path = path;
    this.fileType = fileType;
}
public Path getPath() {
    return path;
}

public FileType getFileType() {
    return fileType;
}
}
