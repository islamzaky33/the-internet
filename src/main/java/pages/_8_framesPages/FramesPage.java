package pages._8_framesPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramesPage {
    WebDriver driver;
    public By nestedFramesLink = By.linkText("Nested Frames");
    public FramesPage(WebDriver driver){
        this.driver = driver;
    }

    /**
     *
     * @return NestedFramesPage to transfer driver to nested frames page
     */
    public NestedFramesPage clickNestedFramesLink(){
        driver.findElement(nestedFramesLink).click();
        return new NestedFramesPage(driver);
    }
}
