package pages._9_Wait_dynamicLoadingPages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class DynamicLoadingExample1Page {
    private WebDriver driver;
    private By startButton = By.cssSelector("#start > button");
    private By loadedText = By.id("finish");
    private By loadingIndicator = By.id("loading");

    public DynamicLoadingExample1Page(WebDriver driver){
        this.driver = driver;
    }

    public void clickStartButton(){
        driver.findElement(startButton).click();

        //Static wait is the worst type of wait ...
        //... because you may wait too long or not long error ...
        //... because fixed duration
//        try {
//            Thread.sleep(10000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        //Explicit Wait ... wait to specific element with specific condition ...
        //... but Implicit wait is must all elements or not .. and only
        // wait locate all elements into DOM without condition ...
        //... and wait automatic into all elements into DOM
        //Create object from WebDriverWait,specific driver and max time wait
//        WebDriverWait wait = new WebDriverWait(driver,
//                Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.invisibilityOf(
//                driver.findElement(loadingIndicator)));
        //until loadingIndicator element is invisible to can complete run of another methods
//        wait.until(ExpectedConditions.visibilityOf(
//                driver.findElement(loadedText)));
        //Explicit wait until loaded text visible

        //Fluent Wait is customize Explicit wait
        //pollingEvery is time to recheck within duration
        //ignoring specific Exception until end duration...
        //... int this case ignore NoSuchElement to sure element is visible
        FluentWait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
        wait.until(ExpectedConditions.visibilityOf(
                driver.findElement(loadedText)));

    }

    public String getLoadedText(){
        return driver.findElement(loadedText).getText();
    }


}
