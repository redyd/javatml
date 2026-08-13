package javatml.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class ResourceLoader {

    /**
     * Load any resources from /resources folder.
     * 
     * @param resourceName
     * @return the content of the file
     * @throws IOException
     */
    public static String loadResourceAsString(String resourceName) throws IOException {
        InputStream inputStream = ResourceLoader.class
                .getClassLoader()
                .getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new IOException("Resource not found : " + resourceName);
        }

        return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
    }
}