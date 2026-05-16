package _3_hoversTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages._3_hoversPages.HoversPage;
import utilities._3_hoversUtilities.FigureCaption;

import static org.testng.Assert.*;

public class HoversTests extends BaseTests {
    @Test
    public void testHoverOverFigure(){
       HoversPage hoversPage = homePage.clickHoversLink();
       int figureIndex = 1;
       FigureCaption figureCaption = hoversPage.hoverOverFigure(figureIndex);

       assertTrue(figureCaption.isDisplayed(), "caption is not displayed");
       //Hard Assert to stop when figureCaption is not displayed

        assertEquals(figureCaption.getName(), "name: user"+figureIndex,
                "The name is incorrect");
        //Verify name under image

        assertEquals(figureCaption.getLinkText(), "View profile",
                "The link text is incorrect");
        //Verify link text under image

        assertTrue(figureCaption.getLink().contains("/users/"+figureIndex), "");

    }
}
