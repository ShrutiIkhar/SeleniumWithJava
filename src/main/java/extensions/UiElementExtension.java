package extensions;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class UiElementExtension {

    public static void performEnterText(WebElement locator, String key){
        locator.click();
        locator.clear();
        locator.sendKeys(key);
    }

    public static  void performClick(WebElement locator){
        locator.click();
    }

    public static void performSubmit(WebElement locator){
        locator.submit();
    }

    public  static  void performDropDownSelectionByText(WebElement locator, String dropdownText){
        var select = new Select(locator);
        select.selectByContainsVisibleText(dropdownText);
    }

    public  static  void performDropDownSelectionByIndex(WebElement locator, int dropdownIndex){
        var select = new Select(locator);
        select.selectByIndex(dropdownIndex);
    }

    public  static  void performDropDownSelectionByValue(WebElement locator, String dropdownValue){
        var select = new Select(locator);
        select.selectByValue(dropdownValue);
    }
}
