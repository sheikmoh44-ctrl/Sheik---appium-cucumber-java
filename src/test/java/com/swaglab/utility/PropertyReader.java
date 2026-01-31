package com.swaglab.utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {

	private static Properties properties;

	public static void loadProperties(String configFile) {
		try {
			FileInputStream fis = new FileInputStream("src\\test\\resources\\config\\" + configFile);
			properties = new Properties();
			properties.load(fis);
			fis.close();
		} catch (IOException e) {
			throw new RuntimeException("Failed to load config properties file");
		}
	}

	public static String getProperty(String key) {
		if (properties == null) {
			throw new IllegalStateException("Properties not loaded. Call loadProperties() first.");
		}
		return properties.getProperty(key);
	}
}
