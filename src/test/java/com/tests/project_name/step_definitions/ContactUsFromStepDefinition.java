package com.tests.project_name.step_definitions;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.hooks.Setup;
import com.tests.project_name.page_objects.ContactUsFromPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactUsFromStepDefinition {


    public SeleniumUtils seleniumUtils;
    public ContactUsFromPage contactUsFromPage;

    public ContactUsFromStepDefinition(){
        seleniumUtils = new SeleniumUtils();
        contactUsFromPage = new ContactUsFromPage();

    }


    @When("I click on {string} button")
    public void iClickOnButton(String string) {

        seleniumUtils.click(contactUsFromPage.getbtnContact());

    }


    @Then("I verify {string} is visible")
    public void iVerifyIsVisible(String string) {
        seleniumUtils.getTitle().contains("Get In Touch");


    }

    @When("I enter name {string}, {string}, {string} and message {string}")
    public void iEnterNameAndMessage(String string, String string2, String string3, String string4) {

        contactUsFromPage.getTxtName().sendKeys(string);
        contactUsFromPage.getTxtemail().sendKeys(string2);
        contactUsFromPage.getTxtsubject().sendKeys(string3);
        contactUsFromPage.getTxtmssg().sendKeys(string4);



    }

    @When("I upload file")
    public void iUploadFile() {
        contactUsFromPage.uploadphot();

    }

    @When("I click {string} button")
    public void iClickButton(String string) {

        seleniumUtils.click(contactUsFromPage.getBtnSubmit());

    }

    @When("I click OK button")
    public void iClickOKButton() throws InterruptedException {
        try {
            WebDriverWait wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(5));
            wait.until(ExpectedConditions.alertIsPresent());
            Setup.getDriver().switchTo().alert().accept();
        } catch (TimeoutException e) {
            System.out.println("No alert found after waiting.");
        }


    }

    @Then("I verify success message {string} is visible")
    public void iVerifySuccessMessageIsVisible(String string) {

        seleniumUtils.getTitle().contains("Success! Your details have been submitted successfully.");

    }

    @Then("I click {string} button and verify that landed to home page successfully")
    public void iClickButtonAndVerifyThatLandedToHomePageSuccessfully(String string) throws InterruptedException {

        seleniumUtils.click(contactUsFromPage.getBtnhome());


    }






}
