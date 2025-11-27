package com.tests.project_name.step_definitions;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.actions.Validations;
import com.tests.project_name.page_objects.RegisterPage;
import com.tests.project_name.utils.FakerUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepDefinition {


    public SeleniumUtils seleniumUtils;
    public RegisterPage registerPage;
    public Validations validations;

    public RegisterStepDefinition(){
        seleniumUtils = new SeleniumUtils();
        registerPage = new RegisterPage();
        validations = new Validations();

    }


//    @Given("I want to navigate to automation website")
//    public void iWantToNavigateToAutomationWebsite() {
//
//    }
    @When("I click on Signup \\/ Login button")
    public void iClickOnSignupLoginButton() {
        seleniumUtils.click(registerPage.getBtnSignlog());

    }

    @When("I verify New User Signup! is visible")
    public void iVerifyNewUserSignupIsVisible() {
        validations.equals(registerPage.gettxtnewuser());

    }


    @When("I enter name {string} and email address'terrell.bergnaum3639@gmail.com'")
    public void iEnterNameAndEmailAddressTerrellBergnaum3639GmailCom(String string) {
       String nameuser = FakerUtils.generateFirstName();
       String emailad = FakerUtils.generateEmail();
       seleniumUtils.writeText(registerPage.getUseremail(), emailad );
       seleniumUtils.writeText(registerPage.getUsername(), nameuser);

    }

    @When("I click Signup button")
    public void iClickSignupButton() {
        seleniumUtils.click(registerPage.getBtnsignup());

    }

    @When("I fill details Name {string}, Email {string}, Password {string}")
    public void iFillDetailsNameEmailPassword(String string, String string2, String string3) {


        registerPage.getName().sendKeys("QAtest");
        
        registerPage.getEmailAdress().sendKeys("terrell.bergnaum3639@gmail.com");
        registerPage.getUserpssword().sendKeys("QAtest123");
    }

    @When("I fill details First name {string}, Last name {string},  Address {string}, Country {string}, State {string}, City {string}, Zipcode {string}, Mobile Number {string}")
    public void iFillDetailsFirstNameLastNameAddressCountryStateCityZipcodeMobileNumber(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {

        registerPage.getFirstname().sendKeys();
        registerPage.getLasttname().sendKeys();
        registerPage.getAdress().sendKeys();
        registerPage.getCountryname().sendKeys();
        registerPage.getStatename().sendKeys();
        registerPage.getCityname().sendKeys();
        registerPage.getZiadresscode().sendKeys();
        registerPage.getNbrphone().sendKeys();



    }

    @When("I Click Create Account button")
    public void iClickCreateAccountButton() {

        seleniumUtils.click(registerPage.getBtnAccount());

    }

    @When("I click Continue button")
    public void iClickContinueButton() {
        seleniumUtils.click(registerPage.getbtnContinue());

    }

    @When("I click Delete Account button")
    public void iClickDeleteAccountButton() {
        seleniumUtils.click(registerPage.getbtndelete());

    }

    @Then("I verify that {string} is visible")
    public void iVerifyThatIsVisible(String string) {
        validations.equals(registerPage.getTxtmssg());


    }


}
