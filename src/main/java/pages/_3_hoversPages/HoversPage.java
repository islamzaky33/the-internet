package pages._3_hoversPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities._3_hoversUtilities.FigureCaption;

public class HoversPage {
    WebDriver driver;
    private By figureBox = By.className("figure");
    //figureBox is div contain img and caption ... generic locator to three image
    private By figureCaption = By.className("figcaption");
    // figcaption is div contain captions under image

    public HoversPage(WebDriver driver){
        this.driver = driver;
    }

    /**
     *
     * @param index 1-based
     *              send index by 1 based to figure1, figure2 ..  and minus one into get method
     */
    public FigureCaption hoverOverFigure(int index){
        WebElement figureElement = driver.findElements(figureBox).get(index-1); //get one element from all elements
        // Actions class contain hover method
        Actions actions = new Actions(driver);
        actions.moveToElement(figureElement).perform();
        // perform method to create actions
        // moveToElement to hover into Element
        // contextClick method into Actions class to right click into Element
        // doubleClick method into Actions class
        // clickAndHold method to hold click into element until load

        return new FigureCaption(figureElement.findElement(figureCaption));
        // each figureElement contain one figureCaption
        // use findElement to search into figureElement
        // figureElement is parent div contain figureCaption div
    }
}
