package utilities._12_navigation_WindowManager;

import org.openqa.selenium.WebDriver;

public class WindowManager {
    private WebDriver driver;

    //Navigation interface is contain all methods of navigation such back, forward, refresh..
    //Navigation is inner interface into WebDriver interface
    WebDriver.Navigation navigation;

    public WindowManager(WebDriver driver) {
        this.driver = driver;
        navigation = driver.navigate();
        //Initialize navigate object into constructor to automatic initial when create ...
        //... object from WindowManager
    }

    public void goBack(){
//        driver.navigate().back();
        //navigate is method return object from Navigation interface

        //Use navigation object from constructor
        navigation.back();
    }

    public void goForward(){
        // driver.navigate().forward();
        navigation.forward();
    }

    public void refresh(){
        navigation.refresh();
    }

    public void goToURL(String url){
        navigation.to(url);
//        driver.get(url);
        // get not contain back and forward so no save history ...
        // ... but history save into browser history.. slide 27 ...Lec 50 Part 5
        //... we use Navigation interface when need back, forward, refresh and go to special page ...
        //... use driver.get when only get url in setup
    }
}
