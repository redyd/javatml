package javatml.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.text.StringEscapeUtils;
import org.apache.commons.text.StringSubstitutor;

import javatml.utils.HtmlFileUtils;

public class Page {

    private static final Map<Class<? extends FileContent>, String> TAGS = Map.of(
            Paragraph.class, "<p class=\"%classes%\">%content%</p>");

    private final List<FileContent> content;
    private final List<FileContent> headerContent;
    private final List<FileContent> footerContent;

    private String title;

    public Page() {
        this.content = new ArrayList<>();
        this.headerContent = new ArrayList<>();
        this.footerContent = new ArrayList<>();

        this.title = "New Page";
    }

    public void setTitle(String string) {
        this.title = StringEscapeUtils.escapeHtml4(string);
    }

    public void addContent(FileContent content) {
        this.content.add(content);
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
            String templatedTag = TAGS.get(contentItem.getClass());

            if (templatedTag != null) {
                StringSubstitutor sub = new StringSubstitutor(Map.of(
                        "classes", contentItem.getClassesAsString(),
                        "content", contentItem.text()));
                        
                sub.setVariablePrefix("%");
                sub.setVariableSuffix("%");

                builder.append(sub.replace(templatedTag));

                // TODO: reccursive handling for nested content
            }
        }
        builder.append("</main>\n");

        builder.append("</body>\n");

        builder.append("</html>\n");

        return builder.toString();
    }

}
