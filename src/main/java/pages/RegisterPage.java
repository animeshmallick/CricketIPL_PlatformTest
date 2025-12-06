package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.DriverFactory;

public class RegisterPage extends BasePage {
    @FindBy(xpath = "//input[@name='name']") WebElement nameField;
    @FindBy(xpath = "//input[@name='phone']") WebElement phoneField;
    @FindBy(xpath = "//input[@name='password']") WebElement passwordField;
    @FindBy(xpath = "//input[@name='confirmPassword']") WebElement confirmPasswordField;
    @FindBy(xpath = "//button[@type='submit']") WebElement registerBtn;

    @Override
    public void validatePage(){
        Assert.assertTrue(nameField.isDisplayed(), "Name field not found on RegisterPage");
        Assert.assertTrue(phoneField.isDisplayed(), "Phone field not found on RegisterPage");
        Assert.assertTrue(passwordField.isDisplayed(), "Password field not found on RegisterPage");
        Assert.assertTrue(confirmPasswordField.isDisplayed(), "Confirm Password field not found on RegisterPage");
        Assert.assertTrue(registerBtn.isDisplayed(), "Register button not found on RegisterPage");
    }

    public AccountOnHoldPage register(String name, String phone, String password) {
        nameField.sendKeys(name);
        phoneField.sendKeys(phone);
        passwordField.sendKeys(password);
        confirmPasswordField.sendKeys(password);
        registerBtn.click();
        return new AccountOnHoldPage();
    }
}
