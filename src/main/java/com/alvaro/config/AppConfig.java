package com.alvaro.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class AppConfig {

    private static final Properties properties = new Properties();

    static {
        try {
            properties.load(Files.newBufferedReader(Paths.get("src/main/resources/application.properties")));
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar configuración", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}