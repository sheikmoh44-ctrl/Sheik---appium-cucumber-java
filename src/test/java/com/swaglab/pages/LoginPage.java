package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import com.swaglab.utility.SessionManager;

public class LoginPage extends SessionManager{
	
	public LoginPage() {
		PageFactory.initElements(new AppiumFieldDecorator(getDriver(), Duration.ofSeconds(10)),this);
	}
	
	@iOSXCUITFindBy(accessibility = "test-Username")
	@AndroidFindBy(accessibility = "test-Username")
	private WebElement txtusername;
	
	@iOSXCUITFindBy(accessibility = "test-Password")
	@AndroidFindBy(accessibility = "test-Password")
	private WebElement txtpassword;
	
	@iOSXCUITFindBy(accessibility = "test-LOGIN")
	@AndroidFindBy(accessibility = "test-LOGIN")
	private WebElement btnLogin;
	
	public void enterUsername(String username) {
		elementSendkeys(txtusername, username);
	}
	
	public void enterPassword(String password) {
		elementSendkeys(txtpassword, password);
	}
	
	public void clickLogin() {
		btnLogin.click();
	}
	
}
