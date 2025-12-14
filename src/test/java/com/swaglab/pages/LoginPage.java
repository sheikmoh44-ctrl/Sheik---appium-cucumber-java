package com.swaglab.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;


import com.swaglab.utility.SessionManager;

public class LoginPage extends SessionManager{
	
	public LoginPage() {
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),this);
	}
	
	@AndroidFindBy(accessibility = "test-Username")
	private WebElement txtusername;
	
	@AndroidFindBy(accessibility = "test-Password")
	private WebElement txtpassword;
	
	@AndroidFindBy(accessibility = "test-LOGIN")
	private WebElement btnLogin;
	
	public void enterUsername(String username) {
		txtusername.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		txtpassword.sendKeys(password);
	}
	
	public void clickLogin() {
		btnLogin.click();
	}
	
}
