package com.autodoc.scanner;
import java.nio.file.Files;
import java.nio.file.Path;
public class ProjectScanner {
    public boolean isValidProjectDirectory(Path projectPath){
       if(projectPath==null){
        return false;
       }
       return Files.exists(projectPath)&&Files.isDirectory(projectPath);
    }
}
