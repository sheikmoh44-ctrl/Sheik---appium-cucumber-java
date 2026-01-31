package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.swaglab.utility.SessionManager;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.HowToUseLocators;
import io.appium.java_client.pagefactory.LocatorGroupStrategy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CartPage extends SessionManager {

	public CartPage() {
		PageFactory.initElements(new AppiumFieldDecorator(getDriver(), Duration.ofSeconds(10)), this);
	}

	@iOSXCUITFindBy(accessibility = "test-Cart")
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(3)")
	private WebElement cartIcon;

	@HowToUseLocators(androidAutomation = LocatorGroupStrategy.ALL_POSSIBLE, iOSXCUITAutomation = LocatorGroupStrategy.ALL_POSSIBLE)
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Bike Light\")")
	@AndroidFindBy(xpath = "//*[@text='Sauce Labs Bike Light']")
	@iOSXCUITFindBy(iOSNsPredicate = "label == 'Sauce Labs Bike Light'")
	@iOSXCUITFindBy(xpath = "//*[@name='Sauce Labs Bike Light']")
	private WebElement textProductName;

	public void openCart() {
		cartIcon.click();
	}

	public String getProductName() {
		return getText(textProductName);
	}
}
