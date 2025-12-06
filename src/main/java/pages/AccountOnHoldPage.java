package pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import pojos.OnHoldInstruction;
import utils.DriverFactory;

public class AccountOnHoldPage extends BasePage {
    @FindBy(tagName = "h1") WebElement pageHeader;
    @FindBy(css = "span.mx-1") WebElement holdInstruction;

    @Getter
    OnHoldInstruction instruction = null;
    @Override
    public void validatePage(){
        Assert.assertEquals(pageHeader.getText(), "Account On Hold", "OrderOnHold page header is not as expected.");
        Assert.assertTrue(holdInstruction.isDisplayed(), "Hold instruction not found on OrderOnHold page.");
        instruction = utils.extract(holdInstruction.getText());
        Assert.assertNotNull(instruction.getActivationCode(), "Hold activation code is not as expected.");
    }
}
