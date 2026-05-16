package _12_navigation_windowManagerTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import utilities._12_navigation_WindowManager.WindowManager;

public class WindowManagerTest extends BaseTests {
    @Test
    public void testNavigation(){
        //try with DynamicLoading page because contain EX1 and EX2 pages
        homePage.clickDynamicLoadingLink().clickDynamicLoadingExample1Link();
        getWindowManager().goBack();
        //getWindowManager is method into BaseTests to can use driver
        getWindowManager().refresh();
        getWindowManager().goForward();
        getWindowManager().goToURL("https://www.google.com/");
    }
}
