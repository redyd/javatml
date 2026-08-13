package javatml.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import javax.management.RuntimeErrorException;

public class HtmlFileUtils {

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