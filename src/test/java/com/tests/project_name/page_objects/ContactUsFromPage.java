package com.tests.project_name.page_objects;

import com.tests.project_name.base.BasePage;
import com.tests.project_name.hooks.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class ContactUsFromPage extends BasePage {

    @FindBy(how = How.XPATH, using = "//a[normalize-space()='Contact us']" )
    private static WebElement btnContact ;
    @FindBy(how = How.XPATH, using = "//h2[normalize-space()='Get In Touch']" )
    private static WebElement txt;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Name']" )
    private static WebElement txtName;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Email']" )
    private static WebElement txtemail;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Subject']" )
    private static WebElement txtsubject;

    @FindBy(how = How.XPATH, using = "//textarea[@id='message']" )
    private static WebElement txtmssg;

    @FindBy(how = How.XPATH, using = "//input[@name='upload_file']" )
    private static WebElement btnUpload;

    @FindBy(how = How.XPATH, using = "//input[@name='submit']" )
    private static WebElement btnSubmit;


    @FindBy(how = How.CSS, using = "a[class='btn btn-success'] span" )
    private static WebElement btnhome;

    public ContactUsFromPage() {
        super(Setup.getDriver());
    }


    public static WebElement getbtnContact(){
        return btnContact;
    }

    public static WebElement getTxt(){
        return txt;
    }

    public static WebElement getTxtName(){
        return txtName ;
    }

    public static WebElement getTxtemail(){
        return txtemail ;
    }

    public static void uploadphot(){
         btnUpload.sendKeys("C:\\Users\\DELL\\Pictures\\MainBefore.jpg"); ;
    }


    public static WebElement getTxtsubject(){
        return txtsubject ;
    }

    public static WebElement getTxtmssg(){
        return txtmssg ;
    }

    public static WebElement getBtnSubmit(){
        return btnSubmit ;
    }

    public static WebElement getBtnhome(){
        return btnhome ;
    }


}
