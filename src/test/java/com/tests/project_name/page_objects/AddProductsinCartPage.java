package com.tests.project_name.page_objects;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.actions.Validations;
import com.tests.project_name.base.BasePage;
import com.tests.project_name.hooks.Setup;
import com.tests.project_name.utils.ConfigFileReader;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddProductsinCartPage extends BasePage {

    public SeleniumUtils seleniumUtils;
    public Validations validations ;
    public ConfigFileReader configFileReader;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'Products')]" )
    private static WebElement btnProduct ;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'Add to cart')]" )
    private static WebElement btnAddtoCart ;

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'btn-success') and contains(@class,'close-modal')]" )
    private static WebElement btnContinue ;
    @FindBy(how = How.XPATH, using = "//a[@data-product-id='7']" )
    private static WebElement btnAddtoCart2 ;

    @FindBy(how = How.XPATH, using = "//u[normalize-space()='View Cart']" )
    private static WebElement btnViewCart ;

    @FindBy(how = How.XPATH, using = "//img[@alt='Website for automation practice']" )
    private static WebElement img ;

    public AddProductsinCartPage() {

        super(Setup.getDriver());
        configFileReader = new ConfigFileReader();
        seleniumUtils = new SeleniumUtils();
        validations = new Validations();

    }

    public void loginWeb(){

        Setup.getDriver().get("https://automationexercise.com/login");

    }

    public void imageWeb(){
        validations.equals(img);
    }

    public void clickProduct() throws InterruptedException {
        Thread.sleep(5000);
        seleniumUtils.click(btnProduct);

    }

    public void clickAddtocart() throws InterruptedException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btnAddtoCart);
        btnAddtoCart.click();

    }

    public void clickContBtn(){


        WebDriverWait wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(10));

        // 1. Attendre qu'il soit visible
        wait.until(ExpectedConditions.visibilityOf(btnContinue));

        // 2. Attendre qu'il soit cliquable
        wait.until(ExpectedConditions.elementToBeClickable(btnContinue));

        // 3. Scroll jusqu'au bouton
        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].scrollIntoView(true);", btnContinue);

        // 4. JS Click (le plus fiable dans les modals)
        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].click();", btnContinue);



    }



    public void clickbtnAddtoCart2(){


        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btnAddtoCart2);
        btnAddtoCart2.click();
    }

    public void clickBtnViewCart(){



        WebDriverWait wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(10));

        // 1. Attendre qu'il soit visible
        wait.until(ExpectedConditions.visibilityOf(btnViewCart));

        // 2. Attendre qu'il soit cliquable
        wait.until(ExpectedConditions.elementToBeClickable(btnViewCart));

        // 3. Scroll jusqu'au bouton
        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].scrollIntoView(true);", btnViewCart);

        // 4. JS Click (le plus fiable dans les modals)
        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].click();", btnViewCart);

    }





}
