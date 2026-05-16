package _13_multiWindowsTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._13_multiWindowsPages.NewWindowPage;
import utilities._13_multiWindowsUtilities.HandleMultiWindows;

import static org.testng.Assert.*;

public class MultiWindowsTest extends BaseTests {
    @Test
    public void testSwitchToTab() {
        NewWindowPage newWindowPage =
                homePage.clickMultiWindowsLink().clickHereLink();

        HandleMultiWindows handleMultiWindows = newWindowPage.passDriverToUtility();
        handleMultiWindows.switchToTab("New Window");

        assertEquals(newWindowPage.getNewWindowHeader(),
                "New Window", "You are in the wrong context");

       // handleMultiWindows.switchBack();
    }
}
