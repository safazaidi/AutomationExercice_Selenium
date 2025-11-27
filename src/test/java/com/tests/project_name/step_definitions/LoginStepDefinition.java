package com.tests.project_name.step_definitions;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.actions.Validations;
import com.tests.project_name.hooks.Setup;
import com.tests.project_name.page_objects.LoginPage;
import com.tests.project_name.utils.ConfigFileReader;
import com.tests.project_name.utils.FakerUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginStepDefinition {

    public SeleniumUtils seleniumUtils;
    public Validations validations;
    public LoginPage loginPage;
    public ConfigFileReader configFileReader;
    public LoginStepDefinition(){
        seleniumUtils = new SeleniumUtils();
        validations = new Validations();
        loginPage = new LoginPage();
        configFileReader = new ConfigFileReader();

    }

    @Given("I am on the automationwebsite login page")
    public void iAmOnTheAutomationwebsiteLoginPage() {
        Setup.getDriver().get("https://automationexercise.com/login");
    }
    @When("I enter an email address")
    public void iEnterAnEmailAddress() {
        String email = FakerUtils.generateEmail();
        //SeleniumUtils.writeText(user, email );
        seleniumUtils.writeText(loginPage.getTxtemail(), email);
        //LoginPage.getTxtemail().sendKeys();

    }
    @When("I enter a password")
    public void iEnterAPassword() {
        String passWord = FakerUtils.generateEmail();
        seleniumUtils.writeText(loginPage.getTxtpassword(), passWord);
        //LoginPage.getTxtpassword().sendKeys("Qatest123");

    }
    @When("I click on the Login button")
    public void iClickOnTheLoginButton() {
        LoginPage.getbtnlg().click();

    }
    @Then("I am redirected to the home page with the email address")
    public void iAmRedirectedToTheHomePageWithTheEmailAddress() {
        validations.equals(LoginPage.getTxtimg());

    }








}
