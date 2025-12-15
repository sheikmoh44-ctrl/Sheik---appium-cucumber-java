package com.swaglab.stepdefinitions;

import org.junit.Assert;

import com.swaglab.pages.LoginPage;
import com.swaglab.pages.ProductsPage;
import com.swaglab.utility.PropertyReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoingSteps {

	LoginPage loginPage = new LoginPage();
	ProductsPage productpage = new ProductsPage();

	@Given("the mobile application is launched")
	public void the_mobile_application_is_launched() {
		//app launched via hooks
	}
	@When("the user signs in using valid credentials")
	public void the_user_signs_in_using_valid_credentials() {
		String username = PropertyReader.getProperty("username");
		String password = PropertyReader.getProperty("password");
		
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.clickLogin();
	}
	@Then("the products catalog should be visible with title {string}")
	public void the_products_catalog_should_be_visible_with_title(String expectedTitle) {
		String actTitle = productpage.getHeaderText();
		Assert.assertEquals(expectedTitle, actTitle);
	}

}
