package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.DriverFactory;
import utils.Utils;

import java.util.List;

abstract public class BasePage {
    public BasePage(){
        PageFactory.initElements(DriverFactory.getDriver(), this);
        validatePage();
    }
    abstract public void validatePage();
    Utils utils = new Utils();
    protected List<WebElement> getElements(By locator){
        return DriverFactory.getDriver().findElements(locator);
    }
}
