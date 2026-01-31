package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import com.swaglab.utility.SessionManager;

public class CheckoutPage extends SessionManager{

	public CheckoutPage() {
		PageFactory.initElements(new AppiumFieldDecorator(getDriver(),Duration.ofSeconds(10)), this);
	}
	
	@iOSXCUITFindBy(accessibility = "test-CHECKOUT")
	@AndroidFindBy(accessibility = "test-CHECKOUT")
	private WebElement btnCheckout;
	
	@iOSXCUITFindBy(accessibility = "test-First Name")
	@AndroidFindBy(accessibility = "test-First Name")
	private WebElement txtFirstName;
	
	@iOSXCUITFindBy(accessibility = "test-Last Name")
	@AndroidFindBy(accessibility = "test-Last Name")
	private WebElement txtLastName;
	
	@iOSXCUITFindBy(accessibility = "test-Zip/Postal Code")
	@AndroidFindBy(accessibility = "test-Zip/Postal Code")
	private WebElement txtZipcode;
	
	@iOSXCUITFindBy(accessibility = "test-CONTINUE")
	@AndroidFindBy(accessibility = "test-CONTINUE")
	private WebElement btnContinue;
	
	@iOSXCUITFindBy(accessibility = "test-FINISH")
	@AndroidFindBy(accessibility = "test-FINISH")
	private WebElement btnFinish;
	
	@iOSXCUITFindBy(xpath = "//*[@name='THANK YOU FOR YOU ORDER']")
	@AndroidFindBy(xpath = "//*[@text=\"THANK YOU FOR YOU ORDER\"]")
	private WebElement orderMessage;
	
	public void clickCheckout() {
		btnCheckout.click();
	}
	
	public void enterFirstName(String firstName) {
		elementSendkeys(txtFirstName, firstName);
	}
	
	public void enterLastName(String lastName) {
		elementSendkeys(txtLastName, lastName);
	}
	
	public void enterZipcode(String zipcode) {
		elementSendkeys(txtZipcode, zipcode);
	}
	
	public void clickContinue() {
		btnContinue.click();
	}
	
	public void clickFinish() {
		swipe();
		btnFinish.click();
	}
	
	public String getOrderMessage() {
		return getText(orderMessage);
	}
}
