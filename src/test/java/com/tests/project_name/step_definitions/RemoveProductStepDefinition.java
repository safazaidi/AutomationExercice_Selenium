package com.tests.project_name.step_definitions;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.page_objects.RemoveProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;

public class RemoveProductStepDefinition {

    public SeleniumUtils seleniumUtils ;
    public RemoveProductsPage removeProductsPage;

    public RemoveProductStepDefinition(){
        seleniumUtils = new SeleniumUtils();
        removeProductsPage = new RemoveProductsPage();
    }


    @When("I add products to cart")
    public void iAddProductsToCart() throws InterruptedException {
        seleniumUtils.wait(5000);
        seleniumUtils.click(removeProductsPage.getBtnAddProduct());


    }

//    @Then("I verify that cart page is displayed")
//    public void iVerifyThatCartPageIsDisplayed() {
//
//
//    }

    @When("I click on {string} button corresponding to particular product")
    public void iClickOnButtonCorrespondingToParticularProduct(String string) {
        seleniumUtils.click(removeProductsPage.getBtnX());


    }

//    @Then("I verify that product is removed from the cart")
//    public void iVerifyThatProductIsRemovedFromTheCart() {
//
//    }


}
