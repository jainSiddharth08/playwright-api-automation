package org.apidemo.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApiTestConfig {

    private final Properties properties = new Properties();

    public ApiTestConfig() {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("api-test.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    // Fallback chain: System property → Env variable → config.properties
    public String get(String key) {
        String value = System.getProperty(key);                     // -Dkey=value
        if (value == null) value = System.getenv(key);             // export KEY=value
        if (value == null) value = properties.getProperty(key);    // config.properties
        return value;
    }

    public String getBaseUrl()     { return get("reqres.base.url"); }
    public String getApiKey()      { return get("reqres.api.key"); }
    public String getEnvironment() { return get("reqres.environment"); }
}