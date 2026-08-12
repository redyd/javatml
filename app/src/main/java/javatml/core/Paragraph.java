package javatml.core;

public class Paragraph extends FileContent {

    private static final String HTML = "<p class=\"%classes%\">%content%</p>";
    private String text;

    public Paragraph(String id, String text) {
        super(id);
        this.text = text;
    }

    public Paragraph(String text) {
        super();
        this.text = text;
    }

    @Override
    public String generateHtml() {
        String html = HTML.replace("%classes%", getClassesAsString());
        html = html.replace("%content%", this.text);
        return html;
    }

}
