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
    
}
