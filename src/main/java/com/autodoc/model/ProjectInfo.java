package com.autodoc.model;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class ProjectInfo {
    
private String name;
private Path rootPath;
private List<ClassifiedFile> files;
private List<ClassInfo> classes;
private List<RelationshipInfo> relationships;

public ProjectInfo(String name, Path rootPath) {
        this.name = name;
        this.rootPath = rootPath;

        this.files = new ArrayList<>();
        this.classes = new ArrayList<>();
        this.relationships = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Path getRootPath() {
        return rootPath;
    }

    public List<ClassifiedFile> getFiles() {
        return List.copyOf(files);
    }

    public List<ClassInfo> getClasses() {
        return List.copyOf(classes);
    }

    public List<RelationshipInfo> getRelationships() {
        return List.copyOf(relationships);
    }

    public void addFile(ClassifiedFile file) {
        files.add(file);
    }

    public void addClass(ClassInfo classInfo) {
        classes.add(classInfo);
    }

    public void addRelationship(RelationshipInfo relationship) {
        relationships.add(relationship);
    }
}

