package pages._2_dropdownPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

public class DropdownPage {
    private WebDriver driver;
    private By dropdownLocator = By.id("dropdown");

    public DropdownPage (WebDriver driver){
        this.driver = driver;
    }

    // Select option from dropdown by visible text
    public void selectFromDropdown(String option){
         Select dropdownElement = new Select(driver.findElement(dropdownLocator));
         dropdownElement.selectByVisibleText(option);
        // findDropdownElement().selectByVisibleText(option);
    }

    // return all selected elements from dropdown and convert to String to can test
    public List<String> getSelectedOptions(){
        // get all selected options
        Select selected = new Select(driver.findElement(dropdownLocator));
        List<WebElement> selectedElements = selected.getAllSelectedOptions();
       // List<WebElement> selectedElements = findDropdownElement().getAllSelectedOptions();
       List<String> selectedOptions = new ArrayList<>();
       //Enhanced for loop to add into list
        for(WebElement element:selectedElements){
            selectedOptions.add(element.getText());
        }
       return selectedOptions;
    }

//    // Find element of dropDown
//    private Select findDropdownElement(){
//        return new Select(driver.findElement(dropdownLocator));
//    }
}
