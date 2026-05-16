package pages._4_keyPressesPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class KeyPressesPage {
    private WebDriver driver;
    private By inputField = By.id("target");
    private By result = By.id("result");

    public KeyPressesPage(WebDriver driver){
        this.driver = driver;
    }

    /**
     *
     * @param text to set into input field
     */
    public void setText(String text){
        driver.findElement(inputField).sendKeys(text);
    }

    /**
     * this method get text from result field
     * @return
     */
    public String getText(){
        return driver.findElement(result).getText();
    }
}
