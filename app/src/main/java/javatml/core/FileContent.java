package javatml.core;

import java.util.ArrayList;
import java.util.List;

public abstract class FileContent {

    private final List<String> classes;
    private final String id;

    public FileContent() {
        this("");
    }

    public FileContent(String id) {
        this.id = id;
        this.classes = new ArrayList<>();
    }

    public abstract String generateHtml();

    public String getId() {
        return id;
    }

    public List<String> getClasses() {
        return classes;
    }

    public String getClassesAsString() {
        return String.join(" ", classes);
    }

    public void addClass(String className) {
        classes.add(className);
    }
}
