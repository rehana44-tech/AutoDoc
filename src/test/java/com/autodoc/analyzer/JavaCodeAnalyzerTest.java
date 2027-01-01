package com.autodoc.analyzer;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import com.autodoc.model.RelationshipInfo;
import com.autodoc.model.RelationshipType;
import com.github.javaparser.ast.CompilationUnit;
public class JavaCodeAnalyzerTest {
      @Test
    void shouldParseJavaSourceCode() {

        JavaCodeAnalyzer analyzer = new JavaCodeAnalyzer();

        String sourceCode = """
                public class Student {
                    private String name;
                }
                """;
                     CompilationUnit result = analyzer.parse(sourceCode);

        assertNotNull(result);
    }
    @Test
void shouldExtractClassNames() {

    JavaCodeAnalyzer analyzer = new JavaCodeAnalyzer();

    String sourceCode = """
            class Student {}
            interface Printable {}
            class Teacher {}
            """;

    List<String> result = analyzer.extractClassNames(sourceCode);

    assertEquals(List.of("Student", "Teacher"), result);
}
@Test
void shouldExtractInterfaceNames() {

    JavaCodeAnalyzer analyzer = new JavaCodeAnalyzer();

    String sourceCode = """
            class Student {}
            interface Printable {}
            class Teacher {}
            interface Drawable {}
            """;

    List<String> result = analyzer.extractInterfaceNames(sourceCode);

    assertEquals(List.of("Printable", "Drawable"), result);
}
@Test
void shouldExtractMethodNames() {

    JavaCodeAnalyzer analyzer = new JavaCodeAnalyzer();

    String sourceCode = """
            class Student {
                void study() {}
                void attendClass() {}
            }

            class Teacher {
                void teach() {}
            }
            """;

    List<String> result = analyzer.extractMethodNames(sourceCode);

    assertEquals(
            List.of("study", "attendClass", "teach"),
            result
    );
}
@Test
void shouldExtractFieldNames() {

    JavaCodeAnalyzer analyzer = new JavaCodeAnalyzer();

    String sourceCode = """
            class Student {
                String name, nickname;
                int age;
                double gpa;
            }
            """;

    List<String> result = analyzer.extractFieldNames(sourceCode);

    assertEquals(
            List.of("name", "nickname", "age", "gpa"),
            result
    );
}
@Test
void shouldExtractConstructorNames() {

    JavaCodeAnalyzer analyzer = new JavaCodeAnalyzer();

    String sourceCode = """
            class Student {
                Student() {}
            }

            class Teacher {
                Teacher(String name) {}
            }
            """;

    List<String> result = analyzer.extractConstructorNames(sourceCode);

    assertEquals(List.of("Student", "Teacher"), result);
}

@Test
void shouldExtractCompleteRelationships() {
JavaCodeAnalyzer analyzer=new JavaCodeAnalyzer();

    String sourceCode = """
            class Dog extends Animal implements Pet, Trainable {
            }

            class Cat extends Mammal implements Pet {
            }
            """;

    List<RelationshipInfo> relationships =
            analyzer.extractRelationships(sourceCode);

    assertEquals(5, relationships.size());

    assertEquals("Dog", relationships.get(0).getSourceName());
    assertEquals("Animal", relationships.get(0).getTargetName());
    assertEquals(RelationshipType.EXTENDS,
            relationships.get(0).getRelationshipType());

    assertEquals("Dog", relationships.get(1).getSourceName());
    assertEquals("Pet", relationships.get(1).getTargetName());
    assertEquals(RelationshipType.IMPLEMENTS,
            relationships.get(1).getRelationshipType());

    assertEquals("Dog", relationships.get(2).getSourceName());
    assertEquals("Trainable", relationships.get(2).getTargetName());
    assertEquals(RelationshipType.IMPLEMENTS,
            relationships.get(2).getRelationshipType());

    assertEquals("Cat", relationships.get(3).getSourceName());
    assertEquals("Mammal", relationships.get(3).getTargetName());
    assertEquals(RelationshipType.EXTENDS,
            relationships.get(3).getRelationshipType());
    assertEquals("Cat", relationships.get(4).getSourceName());
assertEquals("Pet", relationships.get(4).getTargetName());
assertEquals(RelationshipType.IMPLEMENTS,
        relationships.get(4).getRelationshipType());        
}
}
