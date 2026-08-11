package javatml.core;

public class Paragraph extends FileContent {

    private String text;

    public Paragraph(String text) {
        this.text = text;
    }

    @Override
    public String text() {
        return text;
    }

}
