package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.DriverFactory;

public class LoginPage extends BasePage {
    @FindBy(xpath = "//input[@placeholder='Phone Number']") WebElement phoneTextBox;
    @FindBy(xpath = "//input[@placeholder='Password']") WebElement passwordTextBox;
    @FindBy(xpath = "//button[@type='submit']") WebElement loginBtn;

    @Override
    public void validatePage() {
        Assert.assertTrue(phoneTextBox.isDisplayed());
        Assert.assertTrue(passwordTextBox.isDisplayed());
        Assert.assertTrue(loginBtn.isDisplayed());
    }

    public DashboardPage login(String phone, String password){
        phoneTextBox.sendKeys(phone);
        passwordTextBox.sendKeys(password);
        loginBtn.click();
        return new DashboardPage();
    }
}
