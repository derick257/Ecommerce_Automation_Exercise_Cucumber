package org.AutomationExercise.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AutomationExercise.pages.ContactUsPage;
import org.AutomationExercise.pages.HomePage;
import org.testng.Assert;

import java.util.Map;

public class ContactUsSteps {
    private HomePage homePage = new HomePage();
    private ContactUsPage contactUsPage = new ContactUsPage();

    @Given("user in on Contact Us page")
    public void user_in_on_contact_us_page() {
        homePage.clickContactUs();
        Assert.assertTrue(contactUsPage.verifyContactUsPage("Automation Exercise - Contact Us"), "Failed to navigate to Contact Us Page");
    }

    @When("user enters form details")
    public void user_enters_form_details(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> formDetails = dataTable.asMap(String.class, String.class);
        contactUsPage.fillContactForm(formDetails);
    }

    @When("user clicks on submit button")
    public void user_clicks_on_submit_button() {
        contactUsPage.clickSubmit();
    }

    @Then("success message should be displayed")
    public void success_message_should_be_displayed() {
        Assert.assertTrue(contactUsPage.verifySubmitSuccess_msg(),"failed to submit form, success msg not displayed");
    }
}
