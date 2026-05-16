package pages._11_infiniteScrollPages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class InfiniteScrollPage {
    private WebDriver driver;
    private By paragraphs = By.className("jscroll-added");

    public InfiniteScrollPage(WebDriver driver) {
        this.driver = driver;
    }


    /**
     * Java Docs comment
     * @param index is number of paragraph to scroll to
     */
    public void scrollIntoParagraph(int index){
       JavascriptExecutor javascriptExecutor =  (JavascriptExecutor)driver;

       //JS method to normal scroll
       String script = "window.scrollTo(0, document.body.scrollHeight);";
       //scroll by x,y .. x is horizontal .. y is vertical is height

        //scroll into while loop ... because increase paragraph with each scroll
        //increase while index is less than number of paragraphs into DOM
        while (getNumberOfParagraph() < index) {
            javascriptExecutor.executeScript(script);
            //javaScriptExecuter to execute script window.scrollTo with currently default height is 2 ...
            //...and each loop we execute script is increase height
        }
    }
    public int getNumberOfParagraph(){
        return driver.findElements(paragraphs).size();
        //return number of elements into list
    }
}
