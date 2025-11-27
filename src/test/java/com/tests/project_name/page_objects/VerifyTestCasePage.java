package com.tests.project_name.page_objects;

import com.tests.project_name.base.BasePage;
import com.tests.project_name.hooks.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class VerifyTestCasePage extends BasePage {

    @FindBy(how = How.CSS, using = "a[href='/test_cases']" )
    private static WebElement btnTestcase ;
    @FindBy(how = How.CSS, using = "h2[class='title text-center'] b" )
    private static WebElement txtTEST  ;


    public VerifyTestCasePage() {
        super(Setup.getDriver());
    }

    public static WebElement getBtnTestcase(){
        return btnTestcase;
    }

    public static WebElement getTxtTEST(){
        return txtTEST;
    }

}
