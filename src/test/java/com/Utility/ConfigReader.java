package com.Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    Properties prop;


    public ConfigReader() throws IOException {

        prop = new Properties();

        FileInputStream fis = new FileInputStream(
                "src/test/resources/config/Config.properties");

        prop.load(fis);
    }

    public String getBrowser() {
        return prop.getProperty("browser");
    }

    public String getUrl() {
        return prop.getProperty("url");
    }
    public String getUsername() {
        return prop.getProperty("username");
    }

    public String getPassword() {
        return prop.getProperty("password");
    }

    public String getTimeout() {
        return prop.getProperty("timeout");
    }
}
