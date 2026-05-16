package _1_login;

import _0_base.BaseTests;
import org.testng.annotations.*;
import pages._1_loginPages.LoginPage;
import pages._1_loginPages.SecureAreaPage;

import static org.testng.Assert.*;

public class LoginTests extends BaseTests {
    //Locators and Methods into framework layer into pages
    //run test methods into test layer by call methods from framework layer
    @Test
    public void testLogin(){
        LoginPage loginPage = homePage.clickFormAuthenticationLink();
        loginPage.setUsernameField("tomsmith");
        loginPage.setPasswordField("SuperSecretPassword!");
        SecureAreaPage secureAreaPage = loginPage.clickLoginButton();
        // secureAreaPage.getText();

        // assertEqual to compare actual result with expected
//       assertEquals(secureAreaPage.getText() , " You logged into a secure area!",
//               "The message is incorrect");

        //assertTrue is generic and assertEquals is more detail
        assertTrue(secureAreaPage.getText().contains("You logged into a secure area!"),
                "The message is incorrect");
    }
}
