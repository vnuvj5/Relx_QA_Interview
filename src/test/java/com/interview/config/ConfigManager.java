package com.interview.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigManager.class);
    private static final Properties PROPERTIES = load();

    private ConfigManager() { }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream input = ConfigManager.class.getClassLoader()
                .getResourceAsStream("config/config.properties")) {
            if (input == null) throw new IllegalStateException("config.properties was not found");
            properties.load(input);
            LOGGER.debug("Loaded {} default configuration properties", properties.size());
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load configuration", e);
        }
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            LOGGER.trace("Resolved configuration key '{}' from a JVM property", key);
            return systemValue;
        }
        String environmentValue = System.getenv(key.toUpperCase().replace('.', '_'));
        if (environmentValue != null && !environmentValue.isBlank()) {
            LOGGER.trace("Resolved configuration key '{}' from an environment variable", key);
            return environmentValue;
        }
        LOGGER.trace("Resolved configuration key '{}' from config.properties", key);
        return PROPERTIES.getProperty(key);
    }

    public static int getInt(String key) { return Integer.parseInt(get(key)); }
    public static boolean getBoolean(String key) { return Boolean.parseBoolean(get(key)); }
}
