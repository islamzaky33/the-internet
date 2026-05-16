package _6_JavaScriptAlertTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._6_JavaScriptAlertPages.JavaScriptAlertPage;

import static org.testng.Assert.*;


public class JavaScriptAlertTest extends BaseTests {
    @Test
    public void testAlertAccept() {
        //first is click into javaScript Alerts into home page
        JavaScriptAlertPage javaScriptAlertPage = homePage.clickJavaScriptAlertPageLink();
        //second is click into alert button
        javaScriptAlertPage.clickAlertButton();
        //third is click into ok into alert button
        javaScriptAlertPage.clickToAcceptAlert();
        //assert result
        assertEquals(javaScriptAlertPage.getTextResult(),
                "You successfully clicked an alert", "Incorrect text");
    }

    @Test
    public void testConfirmDismiss() {
        //first is click into javaScript Alerts into home page
        // each time start from homePage to each test is independent to another test...
        //... such when start from JavaScriptAlertPage that's mean you click into all alert by order
        JavaScriptAlertPage javaScriptAlertPage = homePage.clickJavaScriptAlertPageLink();
        javaScriptAlertPage.clickConfirmButton();
        String text = javaScriptAlertPage.getTextAlert();
        javaScriptAlertPage.clickToDismissConfirm();
        assertEquals(javaScriptAlertPage.getTextResult(),
                "You clicked: Cancel", "Incorrect text");
    }

    @Test
    public void testPrompt() {
        //first is click into javaScript Alerts into home page
        JavaScriptAlertPage javaScriptAlertPage = homePage.clickJavaScriptAlertPageLink();
        javaScriptAlertPage.clickPromptButton();
        javaScriptAlertPage.sendKeysToPrompt("Route");
        javaScriptAlertPage.clickToAcceptPrompt();
        //must accept after sendKey to can take result
        assertEquals(javaScriptAlertPage.getTextResult(),
                "You entered: Route",
                "Incorrect message");
    }
}
