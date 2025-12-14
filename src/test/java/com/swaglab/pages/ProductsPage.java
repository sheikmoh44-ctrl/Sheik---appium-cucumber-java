package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import com.swaglab.utility.SessionManager;

public class ProductsPage extends SessionManager{

	public ProductsPage() {
		PageFactory.initElements(new AppiumFieldDecorator(driver,Duration.ofSeconds(10)), this);
	}
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Bike Light\")")
	private WebElement textBikeLight;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"ADD TO CART\")")
	private WebElement btnAddtoCart;
	
	@AndroidFindBy(accessibility = "test-BACK TO PRODUCTS")
	private WebElement btnBack;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"PRODUCTS\")")
	private WebElement textHeader;
	
	
	public String getHeaderText() {
		String text = textHeader.getText();
		return text;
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
