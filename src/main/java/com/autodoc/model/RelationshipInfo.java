package com.autodoc.model;

public class RelationshipInfo {
    private final String sourceName;
    private final String targetName;
    private final RelationshipType relationshipType;
    public RelationshipInfo(String sourceName,String targetName,RelationshipType relationshipType){
        this.sourceName=sourceName;
        this.targetName=targetName;
        this.relationshipType=relationshipType;
    }
public String getSourceName() {
    return sourceName;
}

public String getTargetName() {
    return targetName;
}

public RelationshipType getRelationshipType() {
    return relationshipType;
} 
}
