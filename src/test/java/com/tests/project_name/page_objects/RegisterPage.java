package com.tests.project_name.page_objects;

import com.tests.project_name.base.BasePage;
import com.tests.project_name.hooks.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RegisterPage extends BasePage {

    @FindBy(how = How.XPATH, using = "//a[normalize-space()='Signup / Login']" )
    private static WebElement btnSignlog ;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Name']" )
    private static WebElement username ;

    @FindBy(how = How.XPATH, using = "//input[@data-qa='signup-email']" )
    private static WebElement useremail ;

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Signup']" )
    private static WebElement btnsignup ;

    @FindBy(how = How.XPATH, using = "//input[@id='name']" )
    private static WebElement name ;
    @FindBy(how = How.XPATH, using = "//input[@id='email']" )
    private static WebElement emailAdress ;

    @FindBy(how = How.XPATH, using = "//input[@id='password']" )
    private static WebElement userpssword ;
    @FindBy(how = How.XPATH, using = "//input[@id='first_name']" )
    private static WebElement firstname ;


    @FindBy(how = How.XPATH, using = "//input[@id='last_name']" )
    private static WebElement lasttname ;

    @FindBy(how = How.XPATH, using = "//input[@id='address1']" )
    private static WebElement adress ;
    @FindBy(how = How.XPATH, using = "//select[@id='country']" )
    private static WebElement countryname ;

    @FindBy(how = How.XPATH, using = "//input[@id='state']" )
    private static WebElement statename ;

    @FindBy(how = How.XPATH, using = "//input[@id='city']" )
    private static WebElement cityname ;
    @FindBy(how = How.XPATH, using = "//input[@id='zipcode']" )
    private static WebElement ziadresscode ;

    @FindBy(how = How.XPATH, using = "//input[@id='mobile_number']" )
    private static WebElement nbrphone ;

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Create Account']" )
    private static WebElement btnAccount ;

    @FindBy(how = How.XPATH, using = "//a[@class='btn btn-primary']" )
    private static WebElement btnContinue ;

    @FindBy(how = How.XPATH, using = "//a[normalize-space()='Delete Account']" )
    private static WebElement btndelete ;

    @FindBy(how = How.XPATH, using = "//b[normalize-space()='Account Deleted!']" )
    private static WebElement txtmssg ;

    @FindBy(how = How.XPATH, using = "//h2[normalize-space()='New User Signup!']" )
    private static WebElement txtnewuser ;



    public RegisterPage() {
        super(Setup.getDriver());
    }



    public static WebElement getBtnSignlog() {
        return btnSignlog;
    }
    public static WebElement getUsername() {
        return username;
    }

    public static WebElement getUseremail() {
        return useremail;
    }

    public static WebElement getBtnsignup() {
        return btnsignup;
    }
    public static WebElement getName() {
        return name;
    }


    public static WebElement getUserpssword() {
        return userpssword;
    }

    public static WebElement getFirstname() {
        return firstname ;
    }
    public static WebElement getLasttname() {
        return lasttname;
    }

    public static WebElement getAdress() {
        return adress;
    }
    public static WebElement getCountryname() {
        return countryname;
    }
    public static WebElement getStatename() {
        return statename ;
    }

    public static WebElement getCityname() {
        return cityname ;
    }
    public static WebElement getZiadresscode() {
        return ziadresscode ;
    }
    public static WebElement getNbrphone() {
        return nbrphone ;
    }
    public static WebElement getBtnAccount() {
        return btnAccount ;
    }


    public static WebElement getEmailAdress() {
        return emailAdress ;
    }

    public static WebElement getbtnContinue() {
        return btnContinue ;
    }

    public static WebElement getbtndelete() {
        return btndelete ;
    }
    public static WebElement getTxtmssg() {
        return txtmssg ;
    }

    public static WebElement gettxtnewuser() {
        return txtnewuser ;
    }

}
