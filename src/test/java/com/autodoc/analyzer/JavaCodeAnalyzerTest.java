package com.autodoc.analyzer;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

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
void shouldExtractParentClassNames() {
JavaCodeAnalyzer analyzer=new JavaCodeAnalyzer();
    String sourceCode = """
            class Dog extends Animal {
            }

            interface Pet extends LivingThing {
            }
            """;

    List<String> parentNames =
            analyzer.extractParentClassNames(sourceCode);

    assertEquals(List.of("Animal", "LivingThing"), parentNames);
}
@Test
void shouldExtractImplementedInterfaceNames() {
JavaCodeAnalyzer analyzer=new JavaCodeAnalyzer();
    String sourceCode = """
            class Dog implements Pet, Trainable {
            }
            """;

    List<String> interfaceNames =
            analyzer.extractImplementedInterfaceNames(sourceCode);

    assertEquals(List.of("Pet", "Trainable"), interfaceNames);
}
}
