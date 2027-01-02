package com.autodoc.model;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.autodoc.scanner.FileType;
public class ProjectInfoTest {
    
    @Test
    void shouldStoreProjectInformation() {

        ProjectInfo project = new ProjectInfo(
                "StudentManagementSystem",
                Path.of("projects/StudentManagementSystem")
        );

        assertEquals("StudentManagementSystem", project.getName());
        assertEquals(
                Path.of("projects/StudentManagementSystem"),
                project.getRootPath()
        );

        assertTrue(project.getFiles().isEmpty());
        assertTrue(project.getClasses().isEmpty());
        assertTrue(project.getRelationships().isEmpty());
    }

    @Test
    void shouldAddProjectInformation() {

        ProjectInfo project = new ProjectInfo(
                "StudentManagementSystem",
                Path.of("projects/StudentManagementSystem")
        );

        ClassifiedFile file = new ClassifiedFile(
                Path.of("Student.java"),
                FileType.JAVA
        );

        ClassInfo student = new ClassInfo(
                "Student",
                List.of("name", "age"),
                List.of("study")
        );

        RelationshipInfo relationship = new RelationshipInfo(
                "Student",
                "Person",
                RelationshipType.EXTENDS
        );

        project.addFile(file);
        project.addClass(student);
        project.addRelationship(relationship);

        assertEquals(1, project.getFiles().size());
        assertEquals(1, project.getClasses().size());
        assertEquals(1, project.getRelationships().size());

        assertEquals("Student", project.getClasses().get(0).getName());
    }

    @Test
    void shouldNotAllowDirectModificationOfReturnedLists() {

        ProjectInfo project = new ProjectInfo(
                "TestProject",
                Path.of("projects/TestProject")
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> project.getClasses().add(
                        new ClassInfo("Student", List.of(), List.of())
                )
        );
    }
}
