package org.AutomationExercise.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AutomationExercise.pages.HomePage;
import org.AutomationExercise.pages.Login_SignUpPage;
import org.testng.Assert;

public class LoginSteps {
    Login_SignUpPage loginSignUpPage = new Login_SignUpPage();
    HomePage homePage = new HomePage();

    @Given("user is on Login Page")
    public void user_is_on_login_page() {
    }

    @When("user enters email {string} and password {string}")
    public void user_enters_email_and_password(String email, String password) {
        loginSignUpPage.loginUser(email, password);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginSignUpPage.clickOnLogin();

    }

    @Then("user should logged in successfully with user name {string}")
    public void user_should_logged_in_successfully_with_user_name(String userName) {

        Assert.assertTrue(homePage.verifyLoggedInUser(userName), "Failed to verify logged in User " + userName);
    }

    @Then("login failed  message should be displayed")
    public void login_failed_message_should_be_displayed() {
        loginSignUpPage.verifyLoginFailed();
    }

}
