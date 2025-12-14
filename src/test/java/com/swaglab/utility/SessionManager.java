package com.swaglab.utility;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class SessionManager {

	public static AppiumDriver driver;

	public static void launchDriver() throws MalformedURLException {

		String execution = PropertyReader.getProperty("execution");

		
		if (execution.equalsIgnoreCase("local")) {
			startLocalSession();
		}else {
			startCloudSession();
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
		caps.setCapability("appium:app", System.getProperty("user.dir") + "/" + PropertyReader.getProperty("local.appPath"));
		caps.setCapability("appium:fullReset", true);

		driver = new AndroidDriver(URI.create((PropertyReader.getProperty("local.server"))).toURL(), caps);
	}
	
	 private static void startCloudSession() throws MalformedURLException {
		 	UiAutomator2Options caps = new UiAutomator2Options();
	        caps.setCapability("appium:deviceName", PropertyReader.getProperty("bs.device"));
	        caps.setCapability("appium:platformVersion", PropertyReader.getProperty("bs.osVersion"));
	        caps.setCapability("appium:app", PropertyReader.getProperty("bs.app"));
	        
	        String cloudUrl = "https://" +
	                PropertyReader.getProperty("bs.username") + ":" +
	                PropertyReader.getProperty("bs.accessKey") + "@" +
	                PropertyReader.getProperty("bs.server") + "/wd/hub";

	        driver = new AndroidDriver(URI.create((cloudUrl)).toURL(), caps);
	    }

	public static void terminateDriver() {
		if (driver != null) {
		    driver.quit();
		}
	}

	public static AppiumDriver getDriver() {
		return driver;
	}

	public void swipe() {
		Dimension size = driver.manage().window().getSize();
		int width = size.getWidth();
		int height = size.getHeight();

		int centerx = width / 2;
		int startY = (int) (height * 0.80);
		int endY = (int) (height * 0.20);

		PointerInput pointerInput = new PointerInput(Kind.TOUCH, "finger1");
		Sequence sequence = new Sequence(pointerInput, 0);

		sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(1), Origin.viewport(), centerx, startY));
		sequence.addAction(pointerInput.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		sequence.addAction(new Pause(pointerInput,Duration.ofMillis(200)));
		sequence.addAction(pointerInput.createPointerMove(Duration.ofMillis(600), Origin.viewport(), centerx, endY));
		sequence.addAction(pointerInput.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		RemoteWebDriver remoteWebdriver = (RemoteWebDriver) driver;
		remoteWebdriver.perform(Arrays.asList(sequence));
		
	}

	public WebElement visibilityOfElement(String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}
}
