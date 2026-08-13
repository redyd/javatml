package javatml.core;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javatml.utils.HtmlPathCleaner;

public abstract class FileContent {

    private final List<String> classes;
    private final String id;

    public FileContent() {
        this(null);
    }

    public FileContent(String id) {
        if (id == null) {
            id = UUID.randomUUID().toString();
        }

        this.id = HtmlPathCleaner.clean(id);
        this.classes = new ArrayList<>();
    }

    public abstract String generateHtml();

    public String getId() {
        return id;
    }

    public String htmlFormatedId() {
        return "id=" + this.id + "";
    }

    public String htmlFormatedClasses() {
        String classes = getClassesAsString();
        return classes.isBlank() ? "" : "class=\"" + classes + "\"";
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
