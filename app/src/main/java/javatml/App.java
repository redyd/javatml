package javatml;

import java.io.IOException;

import javatml.core.Page;
import javatml.http.ServerPages;

public class App {

    public static void main(String[] args) throws IOException {
        ServerPages serverPages = new ServerPages();

        Page page = new Page();
        page.setTitle("My HTML File");

        page.addContent("This is a new text");
        
        serverPages.addPage("home", page);
        serverPages.start();
    }

}
