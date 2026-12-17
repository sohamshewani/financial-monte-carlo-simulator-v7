package com.financialsimulator.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private static final String CONFIG_FILE_PATH = "src/main/resources/application.properties";
    private static Properties config;

    static {
        config = new Properties();
        try (FileInputStream fis = new FileInputStream(new File(CONFIG_FILE_PATH))) {
            config.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file", e);
        }
    }

    public static String getProperty(String key) {
        return config.getProperty(key);
    }
}