package com.tests.project_name.step_definitions;

import com.tests.project_name.page_objects.AddProductsinCartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddProductsinCartStepDefinition {

    public AddProductsinCartPage addProductsinCartPage;
    public   AddProductsinCartStepDefinition(){
        addProductsinCartPage = new AddProductsinCartPage();
    }

    @Given("I want to navigate to automation website")
    public void iWantToNavigateToAutomationWebsite() {
        addProductsinCartPage.loginWeb();

    }

    @Then("I verify that home page is visible successully")
    public void iVerifyThatHomePageIsVisibleSuccessully() {

        addProductsinCartPage.imageWeb();

    }

    @When("I click on products button")
    public void iClickOnProductsButton() throws InterruptedException {
        addProductsinCartPage.clickProduct();

    }

    @When("I hover over first product and click on {string} button")
    public void iHoverOverFirstProductAndClickOnButton(String string) throws InterruptedException {
        addProductsinCartPage.clickAddtocart();

    }

    @When("I click on continue shopping button")
    public void iClickOnContinueShoppingButton() {
        addProductsinCartPage.clickContBtn();

    }

    @When("I hover over second product and click on add to cart")
    public void iHoverOverSecondProductAndClickOnAddToCart() {
        addProductsinCartPage.clickbtnAddtoCart2();

    }

    @When("I click on view cart button")
    public void iClickOnViewCartButton() {
        addProductsinCartPage.clickBtnViewCart();

    }

//    @Then("I verify both products are added to cart")
//    public void iVerifyBothProductsAreAddedToCart() {
//
//    }





}
