package org.apidemo.config;

import org.apidemo.exceptions.ConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApiTestConfig {

    private final Properties properties = new Properties();

    public ApiTestConfig() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("api-test.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException exception) {
            throw new ConfigurationException("Failed to load api-test.properties", exception);
        }
    }

    public String get(String key) {
        String value = System.getProperty(key);
        if (isBlank(value)) {
            value = System.getenv(key);
        }
        if (isBlank(value)) {
            value = System.getenv(toEnvironmentKey(key));
        }
        if (isBlank(value)) {
            value = properties.getProperty(key);
        }
        return value;
    }

    public String getRequired(String key) {
        String value = get(key);
        if (isBlank(value)) {
            throw new ConfigurationException("Missing required configuration value: " + key);
        }
        return value;
    }

    public String getBaseUrl() {
        return get("reqres.base.url");
    }

    public String getApiKey() {
        return get("reqres.api.key");
    }

    public String getEnvironment() {
        return get("reqres.environment");
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String toEnvironmentKey(String key) {
        return key.toUpperCase().replace('.', '_');
    }
}
