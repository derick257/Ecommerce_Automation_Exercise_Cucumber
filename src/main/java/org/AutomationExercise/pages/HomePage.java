package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage() {
        super(DriverFactory.getDriver());
    }

    @FindBy(xpath = "//a[text() = ' Logged in as ']//b")
    private WebElement loggedInUser;

    @FindBy(xpath = "//a[@href='/contact_us']")
    private WebElement contactUsTab;

    @FindBy(xpath = "//a[@href='/login']")
    private WebElement login_SignUptab;


    public boolean verifyLoggedInUser(String expectedUserName) {
        boolean flag = false;
        try {
            String actualUserName = getText(loggedInUser, " Logged in user");
            if (expectedUserName.equalsIgnoreCase(actualUserName)) {
                flag = true;
                System.out.println("[Info] " + expectedUserName + " logged in successfully");
            }
        } catch (Exception e) {
            throw new RuntimeException("[Error] Failed to verify logged in User " + expectedUserName, e);
        }

        return flag;
    }

    public void clickContactUs() {
        clickOn(contactUsTab, "Contact Us Tab");
    }

    public void clickLoginSignUp() {
        clickOn(login_SignUptab, "Login/SignUp Tab");
    }

}
