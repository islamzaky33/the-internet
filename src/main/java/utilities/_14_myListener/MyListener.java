package utilities._14_myListener;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.events.WebDriverListener;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.Set;

//Lec51-Part2
//Implement all methods of WebDriverInterface
//All methods into WebDriverListener have default implement
public class MyListener implements WebDriverListener {

    //beforeGet method occur before each driver.get(url);
    @Override
    public void beforeGet(WebDriver driver, String url) {
        System.out.println("Going to "+url);
    }

    @Override
    public void afterGet(WebDriver driver, String url) {
        System.out.println("Went to " + url);
    }


    /**
     *
     * @param element - decorated WebElement instance
     */
    @Override
    public void beforeClick(WebElement element) {
        System.out.println("beforeClicking, You Clicking on "+element.getText());
    }

    @Override
    public void afterClick(WebElement element) {
        System.out.println("afterClick, You Clicked on "+element.getText());
    }


    /**
     *
     * @param element - decorated WebElement instance
     */
    @Override
    public void beforeGetText(WebElement element) {
        WebDriverListener.super.beforeGetText(element);
    }

    @Override
    public void afterGetText(WebElement element, String result) {
        WebDriverListener.super.afterGetText(element, result);
    }
}
