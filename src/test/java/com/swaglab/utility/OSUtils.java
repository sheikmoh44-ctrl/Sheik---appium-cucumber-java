package com.swaglab.utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class OSUtils {
	

	private static AppiumDriver driver(){
		return SessionManager.getDriver();
	}
	
	
	public static void pressBack() {
		AppiumDriver driver = driver();
		if (driver instanceof AndroidDriver) {
			AndroidDriver androidDriver = (AndroidDriver) driver;
			androidDriver.pressKey(new KeyEvent(AndroidKey.BACK));
		}else {
			driver.navigate().back();
		}
	}
	
	public static void openNotification() {
		AppiumDriver driver = driver();
		if (driver instanceof AndroidDriver) {
			AndroidDriver androidDriver = (AndroidDriver) driver;
			androidDriver.openNotifications();
		}
	}
}
