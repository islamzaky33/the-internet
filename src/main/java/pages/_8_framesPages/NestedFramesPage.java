package pages._8_framesPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage {
    //alert and frames need driver switchTo
    private WebDriver driver;
    private By body = By.tagName("body");
    //each frame contain body element such body to left, body to middle, body to right

    private String topFrameName = "frame-top";
    private String bottomFrameName = "frame-bottom";
    private String leftFrameName = "frame-left";
    private String rightFrameName = "frame-right";
    private String middleFrameName = "frame-middle";

    public NestedFramesPage(WebDriver driver) {
        this.driver = driver;
    }

    //Switch to frame to can interact with content of frame
    //SwitchBack to can return from frame to parent page
    //FrameSet element contain two main elements frame-top and frame-bottom ...
    //...frame-top and frame-bottom contain frameset left,middle,right
    public String getLeftFrameText(){
        driver.switchTo().frame(topFrameName);
        driver.switchTo().frame(leftFrameName);
        //must switch to top frame then to left frame
        String leftText =  driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        //must return to main content to can go to another frame

        // driver.switchTo().parentFrame();
        // driver.switchTo().parentFrame();
        //in this context .. switchTo defaultContent equal two SwitchTo parent
        return leftText;
    }

    public String getBottomFrameText(){
        driver.switchTo().frame(bottomFrameName);
        //one switch to bottom frame
        String bottomText =  driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return bottomText;
    }
}
