package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

   public BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(DriverFactory.getDriver(), this);

    }


    protected void clickOn(WebElement element, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            System.out.println("[Info] clicked on " + elementName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on " + elementName, e);
        }
    }

    protected boolean isDisplayed(WebElement element, String elementName) {
        boolean displayed = false;
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            if (element.isDisplayed()) {
                displayed = true;
                System.out.println("[Info] " + elementName + " displayed");
            }
        } catch (Exception e) {
            throw new RuntimeException(" [Error] isDisplayed Failed on  : " + elementName, e);
        }
        return displayed;
    }

    protected String getText(WebElement element, String elementName) {
        try {
           String text = wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
            System.out.println("[Info] Retrieved text from WebElement " + elementName);
            return text;
        } catch (Exception e) {
            throw new RuntimeException("[Error] Failed to get Text from " + elementName, e);
        }
    }
    protected void setText(WebElement element, String text, String elementName) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element)).clear();
            element.sendKeys(text);
            System.out.println("[Info] Entered "+text+" in " + elementName);
        } catch (Exception e) {
            throw new RuntimeException("[Error] Failed to enter text in " + elementName, e);
        }
    }


}



