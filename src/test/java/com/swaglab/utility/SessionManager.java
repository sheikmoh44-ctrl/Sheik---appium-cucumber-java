package com.swaglab.utility;

import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.ios.IOSDriver;

public class SessionManager extends ActionMethods {

	public static ThreadLocal<AppiumDriver> drivers = new ThreadLocal<>();

	public static void launchDriver() throws MalformedURLException {

		String execution = PropertyReader.getProperty("execution");
		
		switch (execution) {
		case "local":
			startLocalSession();
			break;

		case "cloud":
			startCloudSession();
			break;
		default:
			System.out.println("Invalid Selection");
			break;
		}
		
	}

	private static void startLocalSession() throws MalformedURLException {
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("appium:platformName", PropertyReader.getProperty("platformName"));
		caps.setCapability("appium:automationName", PropertyReader.getProperty("automationName"));
		caps.setCapability("appium:udid", PropertyReader.getProperty("udid"));
		caps.setCapability("appium:deviceName", PropertyReader.getProperty("local.deviceName"));
		caps.setCapability("appium:platformVersion", PropertyReader.getProperty("local.platformVersion"));
		caps.setCapability("appium:appPackage", PropertyReader.getProperty("local.appPackage"));
		caps.setCapability("appium:appActivity", PropertyReader.getProperty("local.appActivity"));
		caps.setCapability("appium:app",
				System.getProperty("user.dir") + "/" + PropertyReader.getProperty("local.appPath"));
		caps.setCapability("appium:fullReset", true);
		
		drivers.set(new AndroidDriver(URI.create((PropertyReader.getProperty("local.server"))).toURL(), caps));
		
		

	}

	private static void startCloudSession() throws MalformedURLException {
		
		String platformName = PropertyReader.getProperty("platformName");
		
		String cloudUrl = "https://" + PropertyReader.getProperty("bs.username") + ":"
				+ PropertyReader.getProperty("bs.accessKey") + "@" + PropertyReader.getProperty("bs.server")
				+ "/wd/hub";
		
		if(platformName.equalsIgnoreCase("android")) {
		
		UiAutomator2Options caps = new UiAutomator2Options();
		caps.setCapability("appium:deviceName", PropertyReader.getProperty("bs.device"));
		caps.setCapability("appium:platformVersion", PropertyReader.getProperty("bs.osVersion"));
		caps.setCapability("appium:app", PropertyReader.getProperty("bs.app"));

		
		
		drivers.set(new AndroidDriver(URI.create((cloudUrl)).toURL(), caps));
		
		}else if (platformName.equalsIgnoreCase("ios")) {
			
			XCUITestOptions caps = new XCUITestOptions();
			caps.setCapability("appium:deviceName", PropertyReader.getProperty("bs.device"));
			caps.setCapability("appium:platformVersion", PropertyReader.getProperty("bs.osVersion"));
			caps.setCapability("appium:app", PropertyReader.getProperty("bs.app"));
			
			drivers.set(new IOSDriver(URI.create(cloudUrl).toURL(),caps));
		}
	}

	public static void terminateDriver() {
		  if (drivers.get() != null) {
		        drivers.get().quit();
		        drivers.remove();
		    }
	}

	public static AppiumDriver getDriver() {
		return drivers.get();
	}



	
}
