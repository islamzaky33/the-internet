package _0_base;

import com.google.common.io.Files;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages._0_homePage.HomePage;
import utilities._12_navigation_WindowManager.WindowManager;
import utilities._14_myListener.MyListener;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class BaseTests {
    private WebDriver driver;
    // Create object from HomePage to send driver
    protected HomePage homePage;

    //Setup method contain max browser and go to URL
    @BeforeClass
    public void setup() {
        //ChromeDriver has parameterize constructor take ChromeOptions
        driver = new ChromeDriver(getChromeOptions());
//        driver.manage().window().maximize();
//          goHome();

        //implicit wait .. poll until timeout expire ...
        //...work with each findElement to only check find element or not ...
        //... but not check to visibility of element and performance
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void goHome() {
        //Listener Lec51-Part2
        //Interface cannot be initialize, so create object from implementing class
        //Listener use to do generic action before or after any driver
        WebDriverListener listener = new MyListener();
        WebDriver decorated = new EventFiringDecorator<>(listener).decorate(driver);
        //create listener to WebDriver by EventFiringDecorate class ...
        //... must use listener instead of driver

//        driver.get("https://the-internet.herokuapp.com/");
        decorated.get("https://the-internet.herokuapp.com/");
        setCookie();
        homePage = new HomePage(decorated);
        //Open the-internet site and pass listener driver to HomePage
    }

    //return driver to WindowManager ...
    //... because no WindowManagerLink into HomePage
    public WindowManager getWindowManager() {
        return new WindowManager(driver);
    }

    //Lec51-Part1- Take screenshot of failure state after test case(method)
    @AfterMethod
    public void recordFailure(ITestResult result) {
        //take screenshot only after failure test case
        if (ITestResult.FAILURE == result.getStatus()) {
            // Object camera = (TakesScreenshot)driver;
            //Casting driver to TakeScreenshot interface
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            //sout to path of screenshot png
//        System.out.println("Screenshot path: " + screenshot.getAbsolutePath());

            //Change path of screenshot to resources folder ...
            //...copy path from content root of resources folder .. then give name of screenshot

            try {
                Files.move(screenshot, new File("src/main/resources/screenshots/"+
                        result.getName()+
                        " "+
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))+".png"));
                //name of screenshot is name of failure method then png
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    //Lec51 - Part3 - Browser Options
    //ChromeOptions when use chrome driver
    private ChromeOptions getChromeOptions(){
        ChromeOptions options = new ChromeOptions();
        //Most common Chrome Options
        options.addArguments("--start-maximized");  //start max browser
        options.addArguments("--incognito");        //private browsing
        //Execute test without open UI, that's save resource of machine and save time
//        options.addArguments("--headless");
        //remove automation control bar
        options.setExperimentalOption("excludeSwitches",
                Arrays.asList("enable-automation"));

        //Can use chromeOption to add extension when run test ...
        //...such add AdBlocker extension when open your website

        return  options;
    }

    //Cookies Lec51 - Part3
    private void setCookie(){
        Cookie cookie = new Cookie("Route", "123");
        driver.manage().addCookie(cookie);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
