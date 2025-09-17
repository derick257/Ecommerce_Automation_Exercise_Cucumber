package org.AutomationExercise.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AutomationExercise.pages.AccountCreatedPage;
import org.AutomationExercise.pages.Login_SignUpPage;
import org.AutomationExercise.pages.RegistrationPage;
import org.testng.Assert;

import java.util.Map;

public class RegistrationSteps {
    Login_SignUpPage loginSignUpPage = new Login_SignUpPage();
    RegistrationPage registrationPage = new RegistrationPage();
    AccountCreatedPage accountCreatedPage = new AccountCreatedPage();

    @Given("User is on Login_SignUp Page")
    public void user_is_on_login_sign_up_page() {
    }


    @When("User enters name {string} and email {string}")
    public void user_enters_name_and_email(String name, String email) {
        loginSignUpPage.registerUser(name, email);
    }

    @When("User clicks on SignUp button")
    public void user_clicks_on_sign_up_button() {
        loginSignUpPage.clickOnSignUp();
    }

    @Then("Email already exist message should be displayed")
    public void email_already_exist_message_should_be_displayed() {
        Assert.assertTrue(loginSignUpPage.verifySignupFailed_msg());

    }

    @Then("User should navigate to Registration page")
    public void user_should_navigate_to_registration_page() {
        Assert.assertTrue(registrationPage.verifyRegistrationPage(),"Failed to navigate to Registration Page");
    }

    @When("User fill Registration details")
    public void user_fill_registration_details(io.cucumber.datatable.DataTable dataTable) {
        Map<String,String> registrationData = dataTable.asMap(String.class,String.class);
        registrationPage.fillRegistrationDetails(registrationData);

    }

    @When("User clicks on Create Account button")
    public void user_clicks_on_create_account_button() {
        registrationPage.clickCreateAccountButton();
    }

    @Then("User should navigate to account created Page")
    public void user_should_navigate_to_account_created_page() {
        Assert.assertTrue(accountCreatedPage.verifyAccountCreatedPage(), "Failed to navigate to Account created page");
    }

    @Then("Account Created message should be displayed")
    public void account_created_message_should_be_displayed() {
       Assert.assertTrue(accountCreatedPage.verifyAccountCreated_msg(), "Account created msg not displayed");
    }



}

