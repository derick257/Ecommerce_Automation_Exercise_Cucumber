package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.Map;

public class ContactUsPage extends BasePage {

    public ContactUsPage() {
        super(DriverFactory.getDriver());
    }

    @FindBy(xpath = "//div[@class = 'contact-form']//div[contains(text(),'Success!')]")
    private WebElement submitSuccess_msg;

    @FindBy(xpath = "//a[@class='btn btn-success']")
    private WebElement home_btn;

    @FindBy(xpath = "//form[@id = 'contact-us-form']//input[@name = 'name']")
    private WebElement name_input;

    @FindBy(xpath = "//form[@id = 'contact-us-form']//input[@name = 'email']")
    private WebElement email_input;

    @FindBy(xpath = "//form[@id = 'contact-us-form']//input[@name = 'subject']")
    private WebElement subject_input;

    @FindBy(xpath = "//form[@id = 'contact-us-form']//textarea[@name = 'message']")
    private WebElement message_input;

    @FindBy(xpath = "//form[@id = 'contact-us-form']//input[@name = 'upload_file']")
    private WebElement uploadFile_input;

    @FindBy(xpath = "//form[@id = 'contact-us-form']//input[@name = 'submit']")
    private WebElement submit_btn;

    public boolean verifySubmitSuccess_msg() {
        return isDisplayed(submitSuccess_msg, "Success message");
    }

    public void clickHome_Btn() {
        clickOn(home_btn, "Home Button");
    }

    public boolean verifyContactUsPage(String expected_title) {
        String actual_title = driver.getTitle().trim();
        boolean flag = false;
        try {
            if (actual_title.equalsIgnoreCase(expected_title)){
                flag = true;
            }
        }
        catch (Exception e){
            throw new RuntimeException("Failed to verify ContactUs Page",e);
        }
        return flag;
    }

    public void fillContactForm (Map<String, String> formDetails){
        setText(name_input,formDetails.get("Name"),"Name field");
        setText(email_input,formDetails.get("Email"),"Email field");
        setText(subject_input,formDetails.get("Subject"),"Subject field");
        setText(message_input,formDetails.get("Message"),"Message field");
    }

    public void clickSubmit(){
        clickOn(submit_btn,"Submit button");
        driver.switchTo().alert().accept();
    }
    public void uploadFile (String file){
        setText(uploadFile_input,file,"Choose File");
    }
}
