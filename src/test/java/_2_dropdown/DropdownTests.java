package _2_dropdown;

import _0_base.BaseTests;
import org.testng.annotations.*;
import pages._2_dropdownPages.DropdownPage;
import java.util.List;
import static org.testng.Assert.*;

public class DropdownTests extends BaseTests {
    @Test
    public void testSelectOption(){
        DropdownPage dropdownPage = homePage.clickDropdownLink();
        String option = "Option 1";
        dropdownPage.selectFromDropdown(option); //locate and find elements
        List<String> selectedOptions = dropdownPage.getSelectedOptions(); // return list of selected items
        // assert to number of options
        assertEquals(selectedOptions.size(), 1, "Incorrect number of options");
        // assert value of option is Option 1
        assertTrue(selectedOptions.contains(option),"The option not selected");
    }
}
