package utilities._13_multiWindowsUtilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.Set;

public class HandleMultiWindows {
    //Switch to new tab by title or url or ...

    private WebDriver driver;

    private By clickHereLink = By.linkText("Click Here");


    //Take driver then switch to new tab
    public HandleMultiWindows(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToTab(String tabTitle) {
        //Handle is random unique identifier for each tab .. to can identify by driver
        //handle multi tabs by driver.getWindowHandles method return handle of each tab ...
        //...then switch to specific tab
        Set<String> windowHandles = driver.getWindowHandles();
        //getWindowHandles is return all handles for open tabs
        System.out.println("Number of open tabs: " + windowHandles.size());


        //Enhanced for loop iterate into list
        for (String windowHandle : windowHandles) {
            System.out.println("Switching to window handle number: " + windowHandle);
            driver.switchTo().window(windowHandle);
            //switch driver to new window
            //get title of current tab and compare
            if (driver.getTitle().equals(tabTitle)) {
                break;
            }
        }

    }

//    //Back to parent tab
//    public void switchBack() {
//        driver.switchTo().defaultContent();
//        System.out.println("We Back to Parent Tab");
//        // System.out.println(driver.findElement(clickHereLink).getText());
//        driver.findElement(clickHereLink).click();
//    }

}
