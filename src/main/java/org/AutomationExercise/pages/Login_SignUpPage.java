package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_SignUpPage extends BasePage {

    public Login_SignUpPage() {
        super(DriverFactory.getDriver());
    }

    @FindBy(xpath = "//input[@name = 'name']")
    WebElement signUp_Name;
    @FindBy(xpath = "//div[@class= 'signup-form']//input[@name = 'email']")
    WebElement signUp_Email;
    @FindBy(xpath = "//button[normalize-space() = 'Signup']")
    private WebElement signUp_btn;
    @FindBy(xpath = "//div[@class = 'signup-form']//p[contains(normalize-space(),'Email Address already exist!')]")
    private WebElement signUpFailed_msg;


    @FindBy(xpath = "//div[@class= 'login-form']//input[@name = 'email']")
    private WebElement login_Email;
    @FindBy(xpath = "//div[@class= 'login-form']//input[@name = 'password']")
    private WebElement login_Password;
    @FindBy(xpath = "//div[@class= 'login-form']//button[normalize-space() = 'Login']")
    private WebElement login_btn;
    @FindBy(xpath = "//div[@class= 'login-form']//p[normalize-space() = 'Your email or password is incorrect!']")
    private WebElement loginFailed_msg;

    public void registerUser(String name, String email) {
        setText(signUp_Name, name, "Name field");
        setText(signUp_Email, email, "Email field");

    }

    public void clickOnSignUp() {
        clickOn(signUp_btn, "Signup Button");
    }

    public boolean verifySignupFailed_msg(){
       return isDisplayed(signUpFailed_msg,"Email exist Message");
    }

    public void loginUser(String email, String password) {
        setText(login_Email, email, "Email field");
        setText(login_Password, password, "Password field");
    }

    public void clickOnLogin() {
        clickOn(login_btn, "Login Button");
    }

    public boolean verifyLoginFailed() {
        return isDisplayed(loginFailed_msg, "Login Failed message");
    }

    public boolean verifyLogin_SignUpPage(String expected_title) {
        String actual_title = driver.getTitle().trim();
        boolean flag = false;
        try {
            if (actual_title.equalsIgnoreCase(expected_title)) {
                flag = true;
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Login/SignUp Page", e);
        }
        return flag;
    }

}
