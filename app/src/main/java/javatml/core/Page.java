package javatml.core;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javatml.utils.BrowserUtils;
import javatml.utils.HtmlFileUtils;

public class Page {

    private final List<FileContent> content;
    private final Map<String, FileContent> ids;

    private String title;
    private boolean autoStyle;
    private String stylePath;

    public Page() {
        this.content = new ArrayList<>();
        this.ids = new HashMap<>();
        this.title = "New Page";
        this.autoStyle = true;
    }

    public void setTitle(String string) {
        this.title = string;
    }

    public void deactivateAutoStyle() {
        this.autoStyle = false;
    }

    public void setStyleFile(Path path) {
        this.autoStyle = false;
        this.stylePath = path;
    }

    public void addContent(FileContent content) {
        this.content.add(content);
        this.ids.put(content.getId(), content);
    }

    public void addContent(String content) {
        this.content.add(new Paragraph(content));
    }

    public void generateAndOpenInBrowser() {
        String htmlContent = buildHtml("");
        Path dir = HtmlFileUtils.createTempDirectory();
        File file = HtmlFileUtils.writeToFile(Path.of(dir, "javatml"), htmlContent);
        BrowserUtils.openInBrowser(file.toURI().toString());
    }

    public String buildHtml(String stylePath) {
        StringBuilder builder = new StringBuilder();

        builder.append("<!DOCTYPE html>\n");
        builder.append("<html>\n");

        builder.append("<head>\n");
        if (this.autoStyle) {
            builder.append("<link rel=\"stylesheet\" href=\"" + stylePath + "\">\n");
        }
        builder.append("<title>").append(title).append("</title>\n");
        builder.append("</head>\n");

        builder.append("<body>\n");

        builder.append("<main>\n");
        for (FileContent contentItem : content) {
            builder.append(contentItem.generateHtml()).append("\n");
        }
        builder.append("</main>\n");

        builder.append("</body>\n");

        builder.append("</html>\n");

        return builder.toString();
    }

}
