package _11_infiniteScrollTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;

public class InfiniteScrollTest extends BaseTests {
    @Test
    public void testInfiniteScrollFifth(){
        homePage.clickInfiniteScrollPageLink().scrollIntoParagraph(5);
    }
}
