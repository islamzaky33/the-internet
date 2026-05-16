package _5_fileUploadedTests;

import _0_base.BaseTests;
import org.testng.annotations.Test;
import pages._5_fileUploadPages.FileUploadPage;
import static org.testng.Assert.*;


public class fileUploadedTest extends BaseTests {
    @Test
    public void testFileUpload() {
        String fileName = "IslamZaky.txt";
        FileUploadPage fileUploadPage = homePage.clickFileUploadLink();
        fileUploadPage.uploadFile("/media/islam/New Volume/Route/9 - Automation/SeleniumProjects/lec48/src/main/resources/" + fileName);
        fileUploadPage.clickSubmitButton();
        assertEquals(fileUploadPage.getFileUploadedName(), fileName,
                "The file is not uploaded success");
    }
}
