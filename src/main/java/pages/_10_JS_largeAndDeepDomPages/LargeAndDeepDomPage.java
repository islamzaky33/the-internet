package pages._10_JS_largeAndDeepDomPages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LargeAndDeepDomPage {
    private WebDriver driver;
    private By table = By.id("large-table");

    public LargeAndDeepDomPage(WebDriver driver) {
        this.driver = driver;
    }

    //This script method to scroll to any webElement into page
    public void scrollToTable(){
        //Cast driver to JavaScriptExecutor to can scroll by executeScript method
        JavascriptExecutor js = (JavascriptExecutor)driver;
        String script = "arguments[0].scrollIntoView()";
        //arguments[0] is placeHolder instead of webElement
        WebElement tableElement = driver.findElement(table);

        js.executeScript(script, tableElement);
        //put tableElement instead of placeHolder into script
    }
}
