package com.autodoc.analyzer;
import java.util.ArrayList;
import java.util.List;

import com.autodoc.model.RelationshipInfo;
import com.autodoc.model.RelationshipType;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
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
public List<String> extractMethodNames(String sourceCode) {

    CompilationUnit compilationUnit = parse(sourceCode);

    List<String> methodNames = new ArrayList<>();

    List<MethodDeclaration> methods =
            compilationUnit.findAll(MethodDeclaration.class);

    for (MethodDeclaration method : methods) {

        methodNames.add(method.getNameAsString());
    }

    return methodNames;
}
public List<String> extractFieldNames(String sourceCode) {

    CompilationUnit compilationUnit = parse(sourceCode);

    List<String> fieldNames = new ArrayList<>();

    List<FieldDeclaration> fields =
            compilationUnit.findAll(FieldDeclaration.class);

    for (FieldDeclaration field : fields) {

        for (var variable : field.getVariables()) {

            fieldNames.add(variable.getNameAsString());
        }
    }

    return fieldNames;
}
public List<String> extractConstructorNames(String sourceCode) {

    CompilationUnit compilationUnit = parse(sourceCode);

    List<String> constructorNames = new ArrayList<>();

    List<ConstructorDeclaration> constructors =
            compilationUnit.findAll(ConstructorDeclaration.class);

    for (ConstructorDeclaration constructor : constructors) {

        constructorNames.add(constructor.getNameAsString());
    }

    return constructorNames;
}


public List<RelationshipInfo> extractRelationships(String sourceCode) {
CompilationUnit compilationUnit = parse(sourceCode);

List<RelationshipInfo> relationships = new ArrayList<>();

List<ClassOrInterfaceDeclaration> declarations =
        compilationUnit.findAll(ClassOrInterfaceDeclaration.class);
        for (ClassOrInterfaceDeclaration declaration : declarations) {

    declaration.getExtendedTypes().forEach(parent -> {

        relationships.add(
                new RelationshipInfo(
                        declaration.getNameAsString(),
                        parent.getNameAsString(),
                        RelationshipType.EXTENDS
                )
        );
    declaration.getImplementedTypes().forEach(interfaceType -> {

    relationships.add(
            new RelationshipInfo(
                    declaration.getNameAsString(),
                    interfaceType.getNameAsString(),
                    RelationshipType.IMPLEMENTS
            )
    );

});
    });
}
return relationships;
}

}
