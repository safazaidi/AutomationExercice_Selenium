package com.tests.project_name.page_objects;

import com.tests.project_name.base.BasePage;
import com.tests.project_name.hooks.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage extends BasePage {

    @FindBy(how = How.XPATH, using = "//a[normalize-space()='Signup / Login']" )
    private static WebElement btnsignlog ;
    @FindBy(how = How.CSS, using = "input[data-qa='login-email']" )
    private static WebElement txtemail ;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Password']" )
    private static WebElement txtpassword ;

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Login']" )
    private static WebElement btnlg;

    @FindBy(how = How.XPATH, using = "//img[@alt='Website for automation practice']" )
    private static WebElement txtimg ;




    public LoginPage() {
        super(Setup.getDriver());
    }

    public static WebElement getBtnsignlog() {
        return btnsignlog;
    }
    public static WebElement getTxtemail() {
        return txtemail;
    }
    public static WebElement getTxtpassword() {
        return txtpassword;
    }

    public static WebElement getbtnlg() {
        return btnlg;
    }

    public static WebElement getTxtimg() {
        return txtimg;
    }


}
