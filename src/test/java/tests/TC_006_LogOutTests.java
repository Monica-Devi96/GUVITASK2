package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import base.ProjectSpecificationMethods;

public class TC_006_LogOutTests extends ProjectSpecificationMethods {

    @Test(priority = 1)
    public void testLogoutAfterLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());

        test.get().log(Status.INFO, "Step 1: Click Login Link");
        loginPage.clickLoginLink();

        test.get().log(Status.INFO, "Step 2: Enter Email and Password");
        loginPage.enterEmail("chitturaju@example.com");
        loginPage.enterPassword("chitturaju");

        test.get().log(Status.INFO, "Step 3: Click Login Button");
        loginPage.clickLoginButton();

        test.get().log(Status.INFO, "Step 4: Verify user is logged in (Logout link visible)");
        Assert.assertTrue(homePage.isLogoutLinkVisible(), "Logout link not visible after login");

        test.get().log(Status.INFO, "Step 5: Click Logout");
        homePage.clickLogoutLink();

        test.get().log(Status.INFO, "Step 6: Verify user is logged out (Login link visible)");
        Assert.assertTrue(homePage.isLoginLinkVisible(), "Login link not visible after logout");

        test.get().log(Status.INFO, "Step 7: Verify redirected to home page");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("demowebshop.tricentis.com"), "Not redirected to homepage after logout");

        test.get().log(Status.PASS, "Logout functionality verified successfully");
    }
}
