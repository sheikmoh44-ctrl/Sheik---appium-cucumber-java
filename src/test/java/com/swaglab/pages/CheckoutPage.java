package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import com.swaglab.utility.SessionManager;

public class CheckoutPage extends SessionManager{

	public CheckoutPage() {
		PageFactory.initElements(new AppiumFieldDecorator(driver,Duration.ofSeconds(10)), this);
	}
	
	@AndroidFindBy(accessibility = "test-CHECKOUT")
	private WebElement btnCheckout;
	
	@AndroidFindBy(accessibility = "test-First Name")
	private WebElement txtFirstName;
	
	@AndroidFindBy(accessibility = "test-Last Name")
	private WebElement txtLastName;
	
	@AndroidFindBy(accessibility = "test-Zip/Postal Code")
	private WebElement txtZipcode;
	
	@AndroidFindBy(accessibility = "test-CONTINUE")
	private WebElement btnContinue;
	
	@AndroidFindBy(accessibility = "test-FINISH")
	private WebElement btnFinish;
	
	@AndroidFindBy(xpath = "//*[@text=\"THANK YOU FOR YOU ORDER\"]")
	private WebElement orderMessage;
	
	public void clickCheckout() {
		btnCheckout.click();
	}
	
	public void enterFirstName(String firstName) {
		txtFirstName.sendKeys(firstName);
	}
	
	public void enterLastName(String lastName) {
		txtLastName.sendKeys(lastName);
	}
	
	public void enterZipcode(String zipcode) {
		txtZipcode.sendKeys(zipcode);
	}
	
	public void clickContinue() {
		btnContinue.click();
	}
	
	public void clickFinish() {
		swipe();
		btnFinish.click();
	}
	
	public String getOrderMessage() {
		return orderMessage.getText();
	}
}
