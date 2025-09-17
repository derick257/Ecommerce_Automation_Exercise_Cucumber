package org.AutomationExercise.pages;

import org.AutomationExercise.driver.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import javax.swing.*;
import java.util.List;

public class ProductPage extends BasePage{

  public ProductPage(){
        super(DriverFactory.getDriver());
    }

    @FindBy(id = "search_product")
    private WebElement searchBox;

    @FindBy(id = "submit_search")
    private WebElement search_btn;

    @FindBy(xpath = "//div[@class = 'product-image-wrapper']")
    private List<WebElement> products;

    @FindBy(xpath = "//div[@class='productinfo text-center']//p")
    private List<WebElement> productsName;

    public void enterProductName(String productName){
        setText(searchBox,productName,"Search Box");
    }
    public void clickSearchBotton(){
        clickOn(search_btn,"Search Botton");
    }

    public boolean verifySearchedProducts(String expectedName){
        boolean flag = false;
        try {
            if(productsName.isEmpty() || productsName == null){
                System.out.println("[Info] Product not found in the searched List");
                return false;
            }
            int count = 0;
            for (WebElement productName : productsName) {
                String productName_txt = productName.getText().trim();
                if (productName_txt.contains(expectedName)) {
                    count++;
                }

                System.out.println(productName_txt);
            }
            System.out.println("count "+count);
            System.out.println("total products "+ productsName.size());
            if (count>0) {
                flag = true;
            }
        }
        catch (Exception e){
            throw new RuntimeException("[Error] List does not contain searched product",e);
        }
        return flag;
    }



}
