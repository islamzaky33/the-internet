package _9_dynamicLoadingTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._9_Wait_dynamicLoadingPages.DynamicLoadingExample1Page;
import pages._9_Wait_dynamicLoadingPages.DynamicLoadingExample2Page;

import static org.testng.Assert.*;


public class DynamicLoadingTest extends BaseTests {
    @Test
    public void testDynamicEx1(){
       DynamicLoadingExample1Page dynamicLoadingExample1Page =
               homePage.clickDynamicLoadingLink().clickDynamicLoadingExample1Link();
       dynamicLoadingExample1Page.clickStartButton();
       assertEquals(dynamicLoadingExample1Page.getLoadedText(),
               "Hello World!",
               "The text is incorrect");

    }

    @Test
    public void testDynamicEx2(){
       DynamicLoadingExample2Page dynamicLoadingExample2Page =
               homePage.clickDynamicLoadingLink().clickDynamicLoadingExample2Link();
       dynamicLoadingExample2Page.clickStartButton();
       assertEquals(dynamicLoadingExample2Page.getLoadedText(),
               "Hello World!",
               "The text is incorrect");
    }
}
