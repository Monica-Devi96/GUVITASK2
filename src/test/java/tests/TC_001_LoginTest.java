package tests;

import base.ProjectSpecificationMethods;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Utility;

public class TC_001_LoginTest extends ProjectSpecificationMethods {

    @DataProvider(name = "loginData")
    public Object[][] loginTestData() {
        String filePath = "src/test/resources/testdata/LoginData.xlsx";
        return Utility.readExcel(filePath, "Sheet1");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password, String expected) {
        // ✅ Create ExtentTest using base class method
        createTest("Login Scenario | Email: " + email);

        try {
        	LoginPage lp = new LoginPage(getDriver()); 
            test.get().log(Status.INFO, "Navigating to Login Page");
            lp.clickLoginLink();

            test.get().log(Status.INFO, "Entering Email: " + email);
            lp.enterEmail(email);

            test.get().log(Status.INFO, "Entering Password");
            lp.enterPassword(password);

            test.get().log(Status.INFO, "Clicking Login button");
            lp.clickLoginButton();

            if (expected.equalsIgnoreCase("success")) {
                Assert.assertTrue(lp.isLoginSuccessful(), "Login should be successful");
                test.get().log(Status.PASS, "✅ Login successful for: " + email);
            } else {
                String actualError = lp.getErrorMessage();
                Assert.assertTrue(
                        actualError.trim().toLowerCase().contains(expected.trim().toLowerCase()),
                        "Expected: " + expected + " but got: " + actualError
                );
                test.get().log(Status.PASS, "✅ Login failed as expected. Error: " + actualError);
            }

        } catch (AssertionError e) {
            test.get().log(Status.FAIL, "❌ Assertion Failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            test.get().log(Status.FAIL, "❌ Exception occurred: " + e.getMessage());
            throw e;
        }
    }
}
