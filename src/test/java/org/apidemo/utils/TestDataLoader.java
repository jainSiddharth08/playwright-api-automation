package org.apidemo.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apidemo.exceptions.DataLoadException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class TestDataLoader {
    private static final Gson GSON = new GsonBuilder().serializeNulls().create();

    private TestDataLoader() {
    }

    public static <T> T[] loadArray(String resourcePath, Class<T[]> type) {
        try (InputStream inputStream = TestDataLoader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new DataLoadException("Test data resource not found: " + resourcePath);
            }

            try (Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
                T[] data = GSON.fromJson(reader, type);
                if (data == null) {
                    throw new DataLoadException("No data found in resource: " + resourcePath);
                }
                return data;
            }
        } catch (IOException exception) {
            throw new DataLoadException("Failed to load test data resource: " + resourcePath, exception);
        }
    }

    public static <T> Object[][] toDataProvider(T[] data) {
        return Arrays.stream(data)
                .map(item -> new Object[]{item})
                .toArray(Object[][]::new);
    }
}
