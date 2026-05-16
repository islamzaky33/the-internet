package pages._7_modalWindow_entryAdPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntryAdPage {
    WebDriver driver;
    private By locator_closeButton = By.xpath("//div[@class='modal-footer']/p");
    // use xpath locator to locate close into ModalWindow
    private By locator_entryAdHeader = By.xpath("//h3[text()='Entry Ad']");
    // use xpath to locate by element h3 then by text
    private By locator_link = By.id("restart-ad");

    public EntryAdPage(WebDriver driver){
        this.driver = driver;
    }

    //firstly must close Modal Window
    public void closeModal(){
        driver.findElement(locator_closeButton).click();
    }
    public String getTextEntryAdHeader(){
        return driver.findElement(locator_entryAdHeader).getText();
    }

    public void clickLink(){
        driver.findElement(locator_link).click();
    }
}
