package com.swaglab.stepdefinitions;

import com.swaglab.pages.ProductsPage;

import io.cucumber.java.en.*;

public class ProductSteps {

	ProductsPage productpage = new ProductsPage();

	@When("the user selects a product")
	public void the_user_selects_a_product() {
		productpage.clickOnBikeLight();
	}
	@When("adds the selected product to the shopping cart")
	public void adds_the_selected_product_to_the_shopping_cart() {
		productpage.addtoCart();
	}

}
