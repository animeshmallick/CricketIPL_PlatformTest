package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.DriverFactory;

public class DashboardPage extends BasePage {
    @FindBy(tagName = "balance") WebElement balance;
    @FindBy(css = "button.hamburger") WebElement hamburgerBtn;
    By series = By.cssSelector("div.series");
    public int getBalance(){
        return Integer.parseInt(balance.getText().substring(1));
    }
    public void validatePage(){
        Assert.assertFalse(getElements(series).isEmpty(), "No Series displayed");
        Assert.assertTrue(getBalance() >= 0, "Invalid Balance found on Dashboard page.");
    }
    public AccountActivationPage openAccountActivationPage(){

    }
}
