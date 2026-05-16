package utilities._3_hoversUtilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FigureCaption {
    private WebElement caption;
    //no need to driver into this class because work after hover into figureElement
    public FigureCaption(WebElement caption){
        this.caption = caption;
    }

    /**
     *
     * @return caption(contain texts under image) is displayed when hover
     */
    public boolean isDisplayed(){
        return caption.isDisplayed();
    }

    private By name = By.tagName("h5");  //name into h5 tag
    public String getName(){
        return caption.findElement(name).getText(); //getText from h5 tag (name element)
    }

    private By link = By.tagName("a");  //link into a tag into caption
    public String getLinkText(){
        return caption.findElement(link).getText();
    }
    public String getLink(){
        return caption.findElement(link).getAttribute("href");
        //getAttribute method to get value of attribute such get value of href attribute to get link
    }
}
