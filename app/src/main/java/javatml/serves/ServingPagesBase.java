package javatml.serves;

import java.io.IOException;

import javatml.utils.ResourceLoader;

public abstract class ServingPagesBase implements ServingPages {

    protected String styles;

    public ServingPagesBase() {
        try {
            ResourceLoader.loadResourceAsString("styles/main.css");
        } catch (IOException e) {
            System.err.println("Could not load default style : " + e.getMessage());
            this.styles = "";
        }
    }

}
