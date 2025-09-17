package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Map;

public class RegistrationPage extends BasePage {

    public RegistrationPage() {
        super(DriverFactory.getDriver());
    }

    @FindBy(xpath = "//input[@name='title']")
    private List<WebElement> titles;
    @FindBy(xpath = "//input[@id='name']")
    private WebElement name;
    @FindBy(xpath = "//input[@id='password']")
    private WebElement password;
    @FindBy(xpath = "//select[@id='days']")
    private WebElement day;
    @FindBy(xpath = "//select[@id='months']")
    private WebElement month;
    @FindBy(xpath = "//select[@id='years']")
    private WebElement year;
    @FindBy(xpath = "//input[@id='newsletter']")
    private WebElement newsLetter;
    @FindBy(xpath = "//input[@id='optin']")
    private WebElement specialOffer;
    @FindBy(xpath = "//input[@id='first_name']")
    private WebElement firstName;
    @FindBy(xpath = "//input[@id='last_name']")
    private WebElement lastName;
    @FindBy(xpath = "//input[@id='company']")
    private WebElement company;
    @FindBy(xpath = "//input[@id='address1']")
    private WebElement address1;
    @FindBy(xpath = "//input[@id='address2']")
    private WebElement address2;
    @FindBy(xpath = "//select[@id='country']")
    private WebElement country;
    @FindBy(xpath = "//input[@id='state']")
    private WebElement state;
    @FindBy(xpath = "//input[@id='city']")
    private WebElement city;
    @FindBy(xpath = "//input[@id='zipcode']")
    private WebElement zipcode;
    @FindBy(xpath = "//input[@id='mobile_number']")
    private WebElement mobile;

    @FindBy(xpath = "//button[normalize-space()='Create Account']")
    private WebElement createAccount_btn;

    public boolean verifyRegistrationPage(){
       boolean flag = false;
        if(driver.getTitle().equalsIgnoreCase("Automation Exercise - Signup")){
            flag = true;
        }
        return flag;
    }

    public void fillRegistrationDetails(Map<String, String> data) {
        boolean found = false;
        try {
            for (WebElement gender : titles) {
                if (gender.getAttribute("Value").equalsIgnoreCase(data.get("Title"))) {
                    clickOn(gender, data.get("Title"));
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new RuntimeException("Invalid gender " + data.get("Title"));
            }
        } catch (Exception e) {
            throw new RuntimeException("[Error] failed to select title ",e);
        }

        setText(name, data.get("Name"),"Name Field" );
        setText(password, data.get("Password"),"Password Field" );

        // DOB
        Select days = new Select(day);
        days.selectByValue(data.get("Day"));

        Select months = new Select(month);
        months.selectByValue(data.get("Month"));

        Select years = new Select(year);
        years.selectByValue(data.get("Year"));

        if(data.get("Newsletter").equalsIgnoreCase("true")){
            clickOn(newsLetter,"Newsletter checkbox");
        }

        if(data.get("SpecialOffer").equalsIgnoreCase("true")){
            clickOn(specialOffer,"SpecialOffer checkbox");
        }

        setText(firstName, data.get("FirstName"),"FirstName Field" );
        setText(lastName, data.get("LastName"),"LastName Field" );
        setText(company, data.get("Company"),"Company Field" );
        setText(address1, data.get("Address1"),"Address1 Field" );
        setText(address2, data.get("Address2"),"Address2 Field" );

        Select countries = new Select(country);
        countries.selectByContainsVisibleText(data.get("Country"));

        setText(state, data.get("State"),"State Field" );
        setText(city, data.get("City"),"City Field" );
        setText(zipcode, data.get("Zipcode"),"Zipcode Field" );
        setText(mobile, data.get("Mobile"),"Mobile Field" );

        }




    public void clickCreateAccountButton() {
    clickOn(createAccount_btn,"CreateAccount Button");
    }


}
