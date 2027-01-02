package com.autodoc.model;

import java.util.List;

public class ClassInfo {
    private final String name;
    private final List<String> fields;
    private final List<String> methods;

    public ClassInfo(String name, List<String> fields, List<String> methods) {
        this.name = name;
        this.fields = List.copyOf(fields);
        this.methods = List.copyOf(methods);
    }

    public String getName() {
        return name;
    }

    public List<String> getFields() {
        return fields;
    }

    public List<String> getMethods() {
        return methods;
    }
}
