package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import com.swaglab.utility.SessionManager;

public class CartPage extends SessionManager{

	public CartPage() {
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),this);
	}
	
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(3)")
	private WebElement cartIcon;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Bike Light\")")
	private WebElement textProductName;
	
	public void openCart() {
		cartIcon.click();
	}
	
	public String getProductName() {
		String text = textProductName.getText();
		return text;
	}
}
