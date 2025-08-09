package tests;

import base.ProjectSpecificationMethods;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import utils.Utility;

public class TC_002_RegisterTest extends ProjectSpecificationMethods {

    @DataProvider(name = "registerData")
    public Object[][] getRegisterData() {
        String path = "src/test/resources/testdata/RegisterData.xlsx";
        return Utility.readExcel(path, "Sheet1");
    }

    @Test(dataProvider = "registerData")
    public void registerTest(String gender, String firstName, String lastName,
                             String email, String password, String expected) {

        String scenarioName = String.format("Register Scenario: %s %s (%s)",
                firstName.isEmpty() ? "NoName" : firstName,
                lastName.isEmpty() ? "" : lastName,
                email.isEmpty() ? "NoEmail" : email);

        createTest(scenarioName);

        try {
            test.get().log(Status.INFO, "Starting registration scenario");

            HomePage home = new HomePage(getDriver());
            RegisterPage register = home.clickRegisterLink();
            test.get().log(Status.INFO, "Navigated to Register page");

            if (expected.toLowerCase().contains("registration completed")) {
                // Ensure unique email for success case
                email = email.replace("@", "+" + System.currentTimeMillis() + "@");
                test.get().log(Status.INFO, "Generated unique email: " + email);
            }

            if (!gender.isEmpty()) {
                register.selectGender(gender);
                test.get().log(Status.INFO, "Selected Gender: " + gender);
            }
            if (!firstName.isEmpty()) {
                register.enterFirstName(firstName);
                test.get().log(Status.INFO, "Entered First Name: " + firstName);
            }
            if (!lastName.isEmpty()) {
                register.enterLastName(lastName);
                test.get().log(Status.INFO, "Entered Last Name: " + lastName);
            }
            if (!email.isEmpty()) {
                register.enterEmail(email);
                test.get().log(Status.INFO, "Entered Email: " + email);
            }
            if (!password.isEmpty()) {
                register.enterPassword(password);
                register.enterConfirmPassword(password);
                test.get().log(Status.INFO, "Entered Password");
            }

            register.clickRegisterButton();
            test.get().log(Status.INFO, "Clicked Register button");

            String actualMessage;
            if (expected.toLowerCase().contains("registration completed")) {
                Assert.assertTrue(register.isRegistrationSuccessful(),
                        "Expected success, but registration may have failed.");
                actualMessage = register.getRegistrationSuccessMessage();
                test.get().log(Status.PASS, "✅ Registration successful: " + actualMessage);
            } else {
                actualMessage = register.getErrorMessage();
                Assert.assertTrue(actualMessage.toLowerCase().contains(expected.toLowerCase()),
                        "\nExpected: " + expected + "\nBut got: " + actualMessage);
                test.get().log(Status.PASS, "✅ Registration failed as expected: " + actualMessage);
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
