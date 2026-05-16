package _10_largeAndDeepDomTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._10_JS_largeAndDeepDomPages.LargeAndDeepDomPage;

public class LargeAndDeepDomTest extends BaseTests {
    @Test
    public void testScrollIntoTable(){
        LargeAndDeepDomPage largeAndDeepDomPage = homePage.clickLargeAndDeepDomPageLink();
        largeAndDeepDomPage.scrollToTable();
    }
}
