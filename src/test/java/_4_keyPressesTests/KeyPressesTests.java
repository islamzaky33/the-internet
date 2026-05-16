package _4_keyPressesTests;

import _0_base.BaseTests;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import pages._4_keyPressesPages.KeyPressesPage;
import static org.testng.Assert.*;

public class KeyPressesTests extends BaseTests {
    @Test
    public void testKeyPresses(){
       KeyPressesPage keyPressesPage = homePage.clickKeyPressesLink();
       keyPressesPage.setText("a" + Keys.BACK_SPACE);
       assertEquals(keyPressesPage.getText(), "You entered: BACK_SPACE",
               "The text is incorrect");

       //write A capital
        //Keys.chart to write two keys in same time
        keyPressesPage.setText(Keys.chord(Keys.SHIFT, "a"));
        assertEquals(keyPressesPage.getText(), "You entered: A",
                "The text is incorrect");

    }
}
