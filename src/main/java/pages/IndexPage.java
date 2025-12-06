package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.DriverFactory;

public class IndexPage extends BasePage {
    @FindBy(xpath = "//button[text()='Login' and @class='btn']") WebElement loginBtn;
    @FindBy(xpath = "//button[text()='Register' and @class='btn']") WebElement registerBtn;
    public IndexPage(){
        DriverFactory.getDriver().get("https://www.cricketipl.in");
        PageFactory.initElements(DriverFactory.getDriver(), this);
        validatePage();
    }

    @Override
    public void validatePage(){
        Assert.assertTrue(loginBtn.isDisplayed(), "Login button not found on IndexPage");
    }

    public RegisterPage openRegisterPage(){
        registerBtn.click();
        return new RegisterPage();
    }
    public LoginPage openLoginPage(){
        loginBtn.click();
        return new LoginPage();
    }
}
