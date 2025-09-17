package org.AutomationExercise.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AutomationExercise.pages.ProductPage;
import org.testng.Assert;

public class SearchSteps {

    ProductPage productPage = new ProductPage();

    @Given("User is on ProductPage")
    public void user_is_on_product_page() {
    }

    @When("User enters product name {string}  in the search box")
    public void user_enters_product_name_in_the_search_box(String productName) {
        productPage.enterProductName(productName);
    }

    @When("User clicks on search Button")
    public void user_clicks_on_search_button() {
        productPage.clickSearchBotton();
    }

    @Then("Related searched products of {string} should be displayed")
    public void related_searched_products_of_should_be_displayed(String productName) {
        Assert.assertTrue(productPage.verifySearchedProducts(productName),"Failed to verify searched products for "+productName);
    }

}
