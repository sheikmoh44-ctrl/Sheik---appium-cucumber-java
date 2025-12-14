package com.swaglab.stepdefinitions;

import org.junit.Assert;

import com.swaglab.pages.CartPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {

	CartPage cartPage = new CartPage();

	@When("navigates to the cart screen")
	public void navigates_to_the_cart_screen() {
		cartPage.openCart();
	}
	@Then("the added product name should be {string}")
	public void the_added_product_name_should_be(String expProductName) {
		String actProductName = cartPage.getProductName();
		Assert.assertEquals("Verify the product name", expProductName, actProductName);
	}
}
