package javatml.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class HtmlFileUtils {

    /**
     * HTML template, use and replace:
     * - %HEAD%
     * - %HEADER%
     * - %MAIN%
     * - %FOOTER%
     */
    public static final String getTemplate() {
        return """
            <!DOCTYPE html>
            <html>
            
                <head>
                    %HEAD%
                </head>

                <body>

                    <header>
                        %HEADER%
                    </header>

                    <main>
                        %MAIN%
                    </main>

                    <footer>
                        %FOOTER%
                    </footer>

                </body>

            </html>
            """;
    }

    /**
     * @param htmlContent
     */
    public static File writeToFile(Path path, String htmlContent) {
        try {
            Files.writeString(path, htmlContent, StandardCharsets.UTF_8);
            return path.toFile();
        } catch (IOException e) {
            throw new RuntimeException("Error occurred while writing or opening the temporary file", e);
        }
    }

    public static Path createTempDirectory() {
        try {
            return Files.createTempDirectory("javatml_" + UUID.randomUUID());
        } catch (IOException e) {
            throw new RuntimeException("Could not create the directory");
        }
    }

}