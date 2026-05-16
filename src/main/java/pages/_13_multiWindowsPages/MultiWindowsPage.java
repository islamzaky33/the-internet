package pages._13_multiWindowsPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MultiWindowsPage {
    private WebDriver driver;
    private By clickHereLink = By.linkText("Click Here");

    public MultiWindowsPage(WebDriver driver) {
        this.driver = driver;
    }

    public NewWindowPage clickHereLink(){
        driver.findElement(clickHereLink).click();
        return new NewWindowPage(driver);
    }

}
