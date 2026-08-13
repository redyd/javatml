package javatml;

import java.io.IOException;

import javatml.core.Page;
import javatml.serves.StaticPages;

public class App {

    public static void main(String[] args) throws IOException {
        StaticPages server = new StaticPages();

        Page page = new Page();
        page.setTitle("My HTML File");

        page.addContent("This is a new text");
        
        server.append("home", page);
        server.run();
    }

}
