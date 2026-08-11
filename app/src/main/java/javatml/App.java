package javatml;

import java.io.IOException;

import javatml.core.Page;
import javatml.core.Paragraph;
import javatml.http.ServerPages;

public class App {

    public static void main(String[] args) throws IOException {
        ServerPages serverPages = new ServerPages();

        Page htmlFile = new Page();
        htmlFile.setTitle("My HTML File");
        htmlFile.addContent(new Paragraph("This is a new text"));

        // serverPages.addPage("/", htmlFile);

        serverPages.start();
    }

}
