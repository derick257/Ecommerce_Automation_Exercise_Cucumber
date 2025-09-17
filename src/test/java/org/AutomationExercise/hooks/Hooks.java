package org.AutomationExercise.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private WebDriver driver;
    @Before
    public void setUp(Scenario scenario){
        driver = DriverFactory.initializeDriver("chrome");
        if(scenario.getSourceTagNames().contains("@Register")){
            driver.get("https://www.automationexercise.com/login");
        }
        else if(scenario.getSourceTagNames().contains("@Search")){
            driver.get("https://www.automationexercise.com/products");
        }
        else if(scenario.getSourceTagNames().contains("@Login")){
            driver.get("https://www.automationexercise.com/login");
        }
        else{
            driver.get("https://www.automationexercise.com/");
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "screenshot");
        }
        DriverFactory.quitDriver();

    }
}
