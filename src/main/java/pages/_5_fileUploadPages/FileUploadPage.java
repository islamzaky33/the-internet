package pages._5_fileUploadPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {
    private WebDriver driver;
    private By chooseFileButton = By.id("file-upload");
    private By uploadButton = By.id("file-submit");
    private By fileUploadedName = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver){
        this.driver = driver;
    }

    /**
     * Three ways to scenario upload file into selenium
     * First way when input tag and type file .. by absolute file path into resource folder and use sendKeys method
     * Second way by Robot class by copy file name from Native Window
     * Third way by JavaScript executer interface
     * @param absoluteFilePath is complete path of the file uploaded
     */
    public void uploadFile(String absoluteFilePath){
        driver.findElement(chooseFileButton).sendKeys(absoluteFilePath);
    }
    public void clickSubmitButton(){
        driver.findElement(uploadButton).click();
    }
    public String getFileUploadedName(){
        return driver.findElement(fileUploadedName).getText();
    }
}
