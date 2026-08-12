package javatml.utils;

import java.awt.Desktop;

public class BrowserUtils {

    public static void openInBrowser(String url) {
        try {
            Desktop desktop = Desktop.getDesktop();
            if (desktop.isSupported(Desktop.Action.BROWSE)) {
                desktop.browse(new java.net.URI(url));
            } else {
                throw new UnsupportedOperationException(
                        "Could not open the browser. Desktop API is not supported on this platform.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while trying to open the browser", e);
        }
    }

}
