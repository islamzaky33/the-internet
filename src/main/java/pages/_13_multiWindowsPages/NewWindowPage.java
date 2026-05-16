package pages._13_multiWindowsPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities._13_multiWindowsUtilities.HandleMultiWindows;

public class NewWindowPage {
    private WebDriver driver;

    private By newWindowHeader = By.tagName("h3");
    // private By newWindowHeader = By.className("div.example > h3");
    //that's tag by className is the best because no h3 element in the old tab

    public NewWindowPage(WebDriver driver) {
        this.driver = driver;
    }


    public String getNewWindowHeader(){
        return driver.findElement(newWindowHeader).getText();
    }

    //Pass driver to HandleMultiWindows to can switch driver into this utility
    public HandleMultiWindows passDriverToUtility(){
        return new HandleMultiWindows(driver);
    }

}
