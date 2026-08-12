package javatml.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javatml.utils.HtmlFileUtils;

public class Page {

    private final List<FileContent> content;
    private final Map<String, FileContent> ids;

    private String title;

    public Page() {
        this.content = new ArrayList<>();
        this.ids = new HashMap<>();

        this.title = "New Page";
    }

    public void setTitle(String string) {
        this.title = string;
    }

    public void addContent(FileContent content) {
        this.content.add(content);
        this.ids.put(content.getId(), content);
    }

    public void addContent(String content) {
        this.content.add(new Paragraph(content));
    }

    public void generateAndOpenInBrowser() {
        String htmlContent = buildHtml();
        HtmlFileUtils.writeToTempFileAndOpenInBrowser(htmlContent);
    }

    public String buildHtml() {
        StringBuilder builder = new StringBuilder();
        builder.append("<!DOCTYPE html>\n");
        builder.append("<html>\n");

        builder.append("<head>\n");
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
