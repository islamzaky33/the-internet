package pages._9_Wait_dynamicLoadingPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingExample2Page {
    private WebDriver driver;
    private By startButton = By.cssSelector("#start > button");
    private By loadedText = By.id("finish"); //loadedText not find into DOM but find when click start button
    private By loadingIndicator = By.id("loading");

    public DynamicLoadingExample2Page(WebDriver driver){
        this.driver = driver;
    }

    public void clickStartButton(){
        driver.findElement(startButton).click();
        //must wait after click start button until loadingIndicator end
        //Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.presenceOfElementLocated(loadedText));
        //first wait 10 seconds until find element into DOM when click start button
        //then wait 10 seconds until visible element into UI after loadIndiator end to can get text
//        wait.until(ExpectedConditions.visibilityOf(
//                driver.findElement(loadedText)));

        //condition check two conditions presenceElement into DOM firstly then visible of element into UI
        //That's condition is more use to more sure each Element is into DOM and into UI
        wait.until(ExpectedConditions.visibilityOfElementLocated(loadedText));
    }

    public String getLoadedText(){
        return driver.findElement(loadedText).getText();
    }
}
