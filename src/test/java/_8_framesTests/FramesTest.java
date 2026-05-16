package _8_framesTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._8_framesPages.NestedFramesPage;

import static org.testng.Assert.*;

public class FramesTest extends BaseTests {
    @Test
    public void testFrames(){
      NestedFramesPage nestedFramesPage =
              homePage.clickFramesLink().clickNestedFramesLink();
      assertEquals(nestedFramesPage.getBottomFrameText(), "BOTTOM",
              "You are in the wrong frame");
      assertEquals(nestedFramesPage.getLeftFrameText(), "LEFT",
              "You are in the wrong frame");

    }
}
