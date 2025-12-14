package com.swaglab.utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {

	 private static Properties properties;
	 
	 private static void loadProperties() {
		 try {
			 FileInputStream fis = new FileInputStream("src\\test\\resources\\config\\config.properties");
			 properties = new Properties();
			 properties.load(fis);
			 fis.close();
		 }catch (IOException e) {
			 throw new RuntimeException("Failed to load config.properties file");
		 }
	 }
	 
	 public static String getProperty(String key) {
		  if (properties == null) {
	            loadProperties();
	        }
	        return properties.getProperty(key);
	 }
}
