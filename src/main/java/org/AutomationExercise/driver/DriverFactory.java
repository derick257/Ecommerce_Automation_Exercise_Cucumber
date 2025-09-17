package org.AutomationExercise.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private static WebDriver driver;
//    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();


    public static WebDriver initializeDriver(String browser){
        switch (browser.toLowerCase()) {
            case ("chrome"): driver = new ChromeDriver();break;
            case("edge"): driver = new EdgeDriver(); break;
            case("firefox"): driver = new FirefoxDriver();break;
            default:
                throw new RuntimeException("Browser not supported : "+browser);

        }
        driver.manage().window().maximize();
        return driver;
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            throw new RuntimeException(" Driver is not initialized or Null");
        }
        return driver;

    }
    public static void quitDriver() {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        }
}
