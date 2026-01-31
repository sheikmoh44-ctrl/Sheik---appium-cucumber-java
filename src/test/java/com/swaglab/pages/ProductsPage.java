package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import com.swaglab.utility.SessionManager;

public class ProductsPage extends SessionManager{

	public ProductsPage() {
		PageFactory.initElements(new AppiumFieldDecorator(getDriver(),Duration.ofSeconds(10)), this);
	}
	
	@iOSXCUITFindBy(xpath = "//*[@label='Sauce Labs Bike Light']")
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Bike Light\")")
	private WebElement textBikeLight;
	
	@iOSXCUITFindBy(xpath = "//*[@label='ADD TO CART']")
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"ADD TO CART\")")
	private WebElement btnAddtoCart;
	
	@iOSXCUITFindBy(accessibility = "test-BACK TO PRODUCTS")
	@AndroidFindBy(accessibility = "test-BACK TO PRODUCTS")
	private WebElement btnBack;
	
	@iOSXCUITFindBy(xpath = "//*[@label='PRODUCTS']")
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"PRODUCTS\")")
	private WebElement textHeader;
	
	
	public String getHeaderText() {
		return getText(textHeader);
	}
	
	public void clickOnBikeLight() {
		textBikeLight.click();
	}
	
	public void addtoCart() {
		swipe();
		btnAddtoCart.click();
		btnBack.click();
	}
		
	
	
}
