package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedPage extends BasePage{

    public AccountCreatedPage(){
        super(DriverFactory.getDriver());
    }

    @FindBy(xpath = "//a[normalize-space()='Continue']")
    private WebElement continue_btn;

    @FindBy(xpath = "//b[normalize-space() ='Account Created!']")
    private WebElement accountCreated_msg;



    public boolean verifyAccountCreatedPage(){
       boolean flag = false;
        if(driver.getTitle().equalsIgnoreCase("Automation Exercise - Account Created")){
            flag = true;
        }
          return flag;
    }

    public void clickContinue(){
        clickOn(continue_btn,"Continue Button");
    }

    public boolean verifyAccountCreated_msg(){
       return isDisplayed(accountCreated_msg, "Account created message");

    }
}
