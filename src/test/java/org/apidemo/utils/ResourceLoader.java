package org.apidemo.utils;

import org.apidemo.exceptions.DataLoadException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class ResourceLoader {

    private ResourceLoader() {
    }

    public static String readResource(String resourcePath) {
        try (InputStream inputStream = ResourceLoader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new DataLoadException("Resource not found: " + resourcePath);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new DataLoadException("Failed to read resource: " + resourcePath, exception);
        }
    }
}
