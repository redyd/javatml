package javatml.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class HtmlFileUtils {

    /**
     * @param htmlContent
     */
    public static void writeToTempFileAndOpenInBrowser(String htmlContent) {
        try {
            Path tempFile = Files.createTempFile("javatml_", ".html");
            Files.writeString(tempFile, htmlContent, StandardCharsets.UTF_8);
            tempFile.toFile();

            BrowserUtils.openInBrowser(tempFile.toUri().toString());
        } catch (IOException e) {
            throw new RuntimeException("Error occurred while writing or opening the temporary file", e);
        }
    }

}