package javatml.core;

import java.util.LinkedList;
import java.util.List;

public class Box extends FileContent {

    public final List<FileContent> children;

    public Box() {
        this(null);
    }

    public Box(String id) {
        super(id);
        this.children = new LinkedList<>();
    }

    public void appendAll(List<FileContent> contents) {
        children.addAll(contents);
    }

    @Override
    public String generateHtml() {
        StringBuilder builder = new StringBuilder();

        for (FileContent element : children) {
            builder.append(element.generateHtml()).append("\n");
        }

        return String.format("<div %s %s>\n%s\n</div>\n", htmlFormatedId(), htmlFormatedClasses(), builder.toString()); 
    }

}
