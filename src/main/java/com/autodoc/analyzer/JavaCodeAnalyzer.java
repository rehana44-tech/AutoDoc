package com.autodoc.analyzer;
import java.util.ArrayList;
import java.util.List;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
public class JavaCodeAnalyzer {
    public CompilationUnit parse(String sourceCode) {

    CompilationUnit compilationUnit =
            StaticJavaParser.parse(sourceCode);

    return compilationUnit;
}
public List<String> extractClassNames(String sourceCode) {

    CompilationUnit compilationUnit = parse(sourceCode);

    List<String> classNames = new ArrayList<>();

    List<ClassOrInterfaceDeclaration> declarations =
            compilationUnit.findAll(ClassOrInterfaceDeclaration.class);

    for (ClassOrInterfaceDeclaration declaration : declarations) {

        if (!declaration.isInterface()) {
            classNames.add(declaration.getNameAsString());
        }
    }

    return classNames;
}
public List<String> extractInterfaceNames(String sourceCode) {

    CompilationUnit compilationUnit = parse(sourceCode);

    List<String> interfaceNames = new ArrayList<>();

    List<ClassOrInterfaceDeclaration> declarations =
            compilationUnit.findAll(ClassOrInterfaceDeclaration.class);

    for (ClassOrInterfaceDeclaration declaration : declarations) {

        if (declaration.isInterface()) {
            interfaceNames.add(declaration.getNameAsString());
        }
    }

    return interfaceNames;
}
}
