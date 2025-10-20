package com.ndc.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties props;

    public ConfigReader() {
        props = new Properties();
        try {
            FileInputStream fis = new FileInputStream("config/credentials.properties");
            props.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
}
