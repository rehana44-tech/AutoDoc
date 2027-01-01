package com.autodoc.model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class RelationshipInfoTest {
     @Test
    void shouldStoreRelationshipInformation() {

        RelationshipInfo relationship =
                new RelationshipInfo(
                        "Dog",
                        "Animal",
                        RelationshipType.EXTENDS
                );

        assertEquals("Dog", relationship.getSourceName());
        assertEquals("Animal", relationship.getTargetName());
        assertEquals(
                RelationshipType.EXTENDS,
                relationship.getRelationshipType()
        );
}
}
