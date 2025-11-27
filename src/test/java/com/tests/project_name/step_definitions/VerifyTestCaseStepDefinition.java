package com.tests.project_name.step_definitions;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.page_objects.VerifyTestCasePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class VerifyTestCaseStepDefinition {

    public SeleniumUtils seleniumUtils;
    public VerifyTestCasePage verifyTestCasePage;

   public VerifyTestCaseStepDefinition(){

       seleniumUtils = new SeleniumUtils();
       verifyTestCasePage = new VerifyTestCasePage();

   }

    @When("I click on Test Cases button")
    public void iClickOnTestCasesButton() {

        seleniumUtils.click(verifyTestCasePage.getBtnTestcase());

    }


    @Then("I verify user that is navigated to test cases page successfully")
    public void iVerifyUserThatIsNavigatedToTestCasesPageSuccessfully() {

        seleniumUtils.getTitle().contains("Test Cases");


    }







}
