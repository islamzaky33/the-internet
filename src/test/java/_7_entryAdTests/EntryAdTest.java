package _7_entryAdTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._7_modalWindow_entryAdPages.EntryAdPage;

import static org.testng.Assert.*;


public class EntryAdTest extends BaseTests {
    @Test
    public void testModals() {
        EntryAdPage entryAdPage = homePage.clickEntryAdlink();
        // add wait time before modal window display
        // must add wait first thing in the page ... because modal window display first thing
        // Static Wait by Thread.sleep mile seconds
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        entryAdPage.closeModal(); //interact with page after close modal window
        assertEquals(entryAdPage.getTextEntryAdHeader(), "Entry Ad", "Invalid Page");
    }

    /**
     * try click link covered by Modal Window ... ElementClickInterceptedException
     */
    @Test
    public void testModalsByClickLink() {
        EntryAdPage entryAdPage = homePage.clickEntryAdlink();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        entryAdPage.closeModal();
        //you can interact with page after close modal window
        entryAdPage.clickLink();
        assertEquals(entryAdPage.getTextEntryAdHeader(), "Entry Ad", "Invalid Page");
    }
}
