package javatml.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Page {

    private final List<FileContent> content;
    private final Map<String, FileContent> ids;

    private String title;

    public Page() {
        this("New Page");
    }

    public Page(String title) {
        this.content = new ArrayList<>();
        this.ids = new HashMap<>();
        this.title = title;
    }

    public void setTitle(String string) {
        this.title = string;
    }

    public String getTitle() {
        return this.title;
    }

    public void addContent(FileContent content) {
        this.content.add(content);
        this.ids.put(content.getId(), content);
    }

    public void addContent(String content) {
        this.content.add(new Paragraph(content));
    }

    public String buildMain() {
        Box box = new Box();
        box.appendAll(content);

        return box.generateHtml();
    }

}
