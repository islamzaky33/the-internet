package pages._1_loginPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage {
    // 1-Driver
    //Same driver between pages
    private WebDriver driver;
    // Receive driver from previous page by same state
    public SecureAreaPage(WebDriver driver){
        this.driver = driver;
    }

    // 2-Locators
    By secureMessage = By.id("flash");

    // 3- Methods contain logic actions
    //getText method
    public String getText(){
        return driver.findElement(secureMessage).getText();
    }
}
