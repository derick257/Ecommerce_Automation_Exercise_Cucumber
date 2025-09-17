package org.AutomationExercise.stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AutomationExercise.pages.HomePage;
import org.AutomationExercise.pages.Login_SignUpPage;
import org.AutomationExercise.utills.ExcelUtility;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class LoginDDTsteps {
   private List<Map<String, String>> testData ;

    Login_SignUpPage loginSignUpPage = new Login_SignUpPage();
    HomePage homePage = new HomePage();
    String username;

    @Given("user is on Login Page for DDT")
    public void user_is_on_login_page_for_ddt() {


    }

    @When("User entered credentials from {string}")
    public void userEnteredCredentialsFrom(String sheetName) {
        testData = new ExcelUtility("src/test/resources/testData/loginData.xlsx").getDataAsList("sheetName");
        for(Map<String,String> rowData : testData){
            String email = rowData.get("email");
            String password = rowData.get("password");
            username = rowData.get("name");

            loginSignUpPage.loginUser(email,password);
        }
    }


    @And("User click on login Button")
    public void user_click_on_login_button() {
        loginSignUpPage.clickOnLogin();
    }

    @Then("User should be navigated to homepage with logged in user")
    public void userShouldBeNavigatedToHomepageWithLoggedInUser() {
      Assert.assertTrue(homePage.verifyLoggedInUser(username));


    }


}
