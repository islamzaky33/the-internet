package pages._1_loginPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    // 1-Driver
    //Same driver between pages
    private WebDriver driver;
    // Receive driver from previous page by same state
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    // 2-Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("#login > button");

    // 3- Methods contain actions
    public void setUsernameField(String username){
        driver.findElement(usernameField).sendKeys(username);
    }
    public void setPasswordField(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public SecureAreaPage clickLoginButton(){
        driver.findElement(loginButton).click();
        return new SecureAreaPage(driver);
    }
}
