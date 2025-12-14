package com.swaglab.stepdefinitions;

import org.junit.Assert;

import com.swaglab.pages.CheckoutPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckoutSteps {

	CheckoutPage checkoutPage = new CheckoutPage();

	@When("the user initiates the checkout process")
	public void the_user_initiates_the_checkout_process() {
		checkoutPage.clickCheckout();
	}
	
	@When("fills in the required checkout details {string} {string} {string}")
	public void fills_in_the_required_checkout_details(String firstName, String lastName, String Zipcode) {
		checkoutPage.enterFirstName(firstName);
		checkoutPage.enterLastName(lastName);
		checkoutPage.enterZipcode(Zipcode);
		checkoutPage.clickContinue();
	}

	@When("completes the purchase")
	public void completes_the_purchase() {
		checkoutPage.clickFinish();
	}
	
	@Then("the order confirmation message should be {string}")
	public void the_order_confirmation_message_should_be(String expectedMessage) {
		String actualMessage = checkoutPage.getOrderMessage();
		Assert.assertEquals("Verify the success Message", expectedMessage, actualMessage);
	}

}
