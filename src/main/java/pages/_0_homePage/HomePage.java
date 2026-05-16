package pages._0_homePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages._10_JS_largeAndDeepDomPages.LargeAndDeepDomPage;
import pages._11_infiniteScrollPages.InfiniteScrollPage;
import pages._13_multiWindowsPages.MultiWindowsPage;
import pages._2_dropdownPages.DropdownPage;
import pages._1_loginPages.LoginPage;
import pages._3_hoversPages.HoversPage;
import pages._4_keyPressesPages.KeyPressesPage;
import pages._5_fileUploadPages.FileUploadPage;
import pages._6_JavaScriptAlertPages.JavaScriptAlertPage;
import pages._7_modalWindow_entryAdPages.EntryAdPage;
import pages._8_framesPages.FramesPage;
import pages._9_Wait_dynamicLoadingPages.DynamicLoadingPage;

public class HomePage {
    private WebDriver driver;
    // this constructor to take driver from basetest
    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public LoginPage clickFormAuthenticationLink(){
        // clickLink("Form Authentication");
        driver.findElement(By.linkText("Form Authentication")).click(); //click into Form Authentication and pass driver to loginPage
        return new LoginPage(driver);
    }

    public DropdownPage clickDropdownLink(){
        // clickLink("Dropdown");
        driver.findElement(By.linkText("Dropdown")).click(); // click into Dropdown and pass driver to next page
        return new DropdownPage(driver);
    }

    public HoversPage clickHoversLink(){
        driver.findElement(By.linkText("Hovers")).click(); // click into Hovers and pass driver to next page
        return new HoversPage(driver);
    }

    public KeyPressesPage clickKeyPressesLink(){
        driver.findElement(By.linkText("Key Presses")).click(); // click into Key Presses and pass driver to next page
        return new KeyPressesPage(driver);
    }

    public FileUploadPage clickFileUploadLink(){
        driver.findElement(By.linkText("File Upload")).click(); // click into File Upload and pass driver to next page
        return new FileUploadPage(driver);
    }

    public JavaScriptAlertPage clickJavaScriptAlertPageLink(){
        driver.findElement(By.linkText("JavaScript Alerts")).click(); // click into File Upload and pass driver to next page
        return new JavaScriptAlertPage(driver);
    }

    public EntryAdPage clickEntryAdlink(){
        driver.findElement(By.linkText("Entry Ad")).click(); // click into File Upload and pass driver to next page
        return new EntryAdPage(driver);
    }

    public FramesPage clickFramesLink(){
        driver.findElement(By.linkText("Frames")).click(); // click into File Upload and pass driver to next page
        return new FramesPage(driver);
    }

    public DynamicLoadingPage clickDynamicLoadingLink(){
        driver.findElement(By.linkText("Dynamic Loading")).click(); // click into File Upload and pass driver to next page
        return new DynamicLoadingPage(driver);
    }

    public LargeAndDeepDomPage clickLargeAndDeepDomPageLink(){
        driver.findElement(By.linkText("Large & Deep DOM")).click(); // click into link and pass driver to next page
        return new LargeAndDeepDomPage(driver);
    }

    public InfiniteScrollPage clickInfiniteScrollPageLink(){
        driver.findElement(By.linkText("Infinite Scroll")).click(); // click into link and pass driver to next page
        return new InfiniteScrollPage(driver);
    }

    public MultiWindowsPage clickMultiWindowsLink(){
        driver.findElement(By.linkText("Multiple Windows")).click(); // click into link and pass driver to next page
        return new MultiWindowsPage(driver);
    }

//    public void clickLink(String linkText){
//        driver.findElement(By.linkText(linkText)).click();
//    }
}
