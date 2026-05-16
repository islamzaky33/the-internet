package pages._6_JavaScriptAlertPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertPage {
    WebDriver driver;
    // locate by visible text so use XPath
    //dot mean into any level
    private By alertButton = By.xpath("//button[contains(.,'Alert')]");
    private By confirmButton = By.xpath("//button[contains(.,'Confirm')]");
    private By promptButton = By.xpath("//button[contains(.,'Prompt')]");
    private By result = By.id("result");

    public JavaScriptAlertPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAlertButton() {
        driver.findElement(alertButton).click();
    }

    public void clickConfirmButton() {
        driver.findElement(confirmButton).click();
    }

    public void clickPromptButton() {
        driver.findElement(promptButton).click();
    }

    //Alert, Confirm and Prompt are three native JavaScript dialog
    //Switch driver from DOM to alert(alerts are alert, confirm and prompt)
    //Handle any alert by switchTo driver from DOM to JS alert
    public void clickToAcceptAlert() {
        driver.switchTo().alert().accept();
    }

    //click cancel into Confirm dialog
    public void clickToDismissConfirm() {
        driver.switchTo().alert().dismiss();
    }

    //send key to prompt dialog
    public void sendKeysToPrompt(String text) {
        driver.switchTo().alert().sendKeys(text);
    }
    public void clickToAcceptPrompt() {
        driver.switchTo().alert().accept();
    }

    //get text from prompt alert
    public String getTextAlert() {
        return driver.switchTo().alert().getText();
    }

    //get text from result
    public String getTextResult() {
        return driver.findElement(result).getText();
    }


}
