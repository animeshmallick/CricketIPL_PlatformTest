package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.*;
import testData.TestData;

public class PlatformTestSteps {
    TestData testData = new TestData();
    IndexPage indexPage;
    RegisterPage registerPage;
    AccountOnHoldPage accountOnHoldPage;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    AccountActivationPage accountActivationPage;

    @Given("we open index page")
    public void openIndexPage(){
        indexPage = new IndexPage();
    }

    @When("user register to the application")
    public void userRegisterToTheApplication() {
        registerPage = indexPage.openRegisterPage();
        accountOnHoldPage = registerPage.register(testData.getCustomerName(), testData.getCustomerPhone(), testData.getCustomerPassword());
    }

    @Then("user should see the OrderOnHold page")
    public void userShouldSeeTheOrderOnHoldPage() {
        Assert.assertEquals(accountOnHoldPage.getInstruction().getSenderPhone(), testData.getCustomerPhone());
        testData.setCustomerActivationCode(accountOnHoldPage.getInstruction().getActivationCode());
    }

    @And("logout")
    public void logout() {
        indexPage = new IndexPage();
    }

    @When("we open login page and login as an admin")
    public void weOpenLoginPageAndLoginAsAnAdmin() {
        loginPage = indexPage.openLoginPage();
        dashboardPage = loginPage.login(testData.getAdminPhone(), testData.getAdminPassword());
    }

    @And("open account activation page and activate the account")
    public void openAccountActivationPageAndActivateTheAccount() {
        accountActivationPage = dashboardPage.openAccountActivationPage();
    }
}
