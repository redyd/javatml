package javatml.core;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.text.StringEscapeUtils;

public abstract class FileContent {

    private final List<String> classes;

    public FileContent() {
        this.classes = new ArrayList<>();
    }

    public List<String> getClasses() {
        return classes;
    }

    public String getClassesAsString() {
        return String.join(" ", classes);
    }

    public void addClass(String className) {
        classes.add(StringEscapeUtils.escapeHtml4(className));
    }

    public abstract String text();
}
