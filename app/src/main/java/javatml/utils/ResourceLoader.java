package javatml.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ResourceLoader {

    public static void copyResourceToFile(String resourceName, Path destinationPath) throws IOException {
        InputStream inputStream = ResourceLoader.class
                .getClassLoader()
                .getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new IOException("Resource not found : " + resourceName);
        }

        try (inputStream) {
            Files.copy(inputStream, destinationPath, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}