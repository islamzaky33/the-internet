package pages._9_Wait_dynamicLoadingPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage {
    private WebDriver driver;
    public DynamicLoadingPage(WebDriver driver){
        this.driver = driver;
    }

    public DynamicLoadingExample1Page clickDynamicLoadingExample1Link(){
        driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click(); // click into File Upload and pass driver to next page
        return new DynamicLoadingExample1Page(driver);
    }

    public DynamicLoadingExample2Page clickDynamicLoadingExample2Link(){
        driver.findElement(By.linkText("Example 2: Element rendered after the fact")).click(); // click into File Upload and pass driver to next page
        return new DynamicLoadingExample2Page(driver);
    }
}
