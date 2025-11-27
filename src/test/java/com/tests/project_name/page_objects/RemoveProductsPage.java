package com.tests.project_name.page_objects;

import com.tests.project_name.actions.SeleniumUtils;
import com.tests.project_name.base.BasePage;
import com.tests.project_name.hooks.Setup;
import com.tests.project_name.step_definitions.RemoveProductStepDefinition;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RemoveProductsPage extends BasePage {

    @FindBy(how = How.CSS, using = "a[data-product-id='3']" )
    private static WebElement btnAddProduct ;

    @FindBy(how = How.XPATH, using = "//i[@class='fa fa-shopping-cart']\n" )
    private static WebElement btnCart ;

    @FindBy(how = How.CSS, using = "tr[id='product-3'] i[class='fa fa-times']" )
    private static WebElement btnX ;

//    @FindBy(how = How.XPATH, using = "" )
//    private static WebElement  ;

    public RemoveProductsPage() {
        super(Setup.getDriver());
    }

    public static WebElement getBtnAddProduct(){
        return btnAddProduct;
    }

    public static WebElement getBtnCart(){
        return btnCart;
    }

    public static WebElement getBtnX(){
        return btnX;
    }
}
