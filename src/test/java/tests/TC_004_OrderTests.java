package tests;

import base.ProjectSpecificationMethods;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import pages.*;

public class TC_004_OrderTests extends ProjectSpecificationMethods {

    @Test(priority = 1)
    public void testSuccessfulOrderPlacement() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        CartPage cartPage = new CartPage(getDriver());
        OrderPage orderPage = new OrderPage(getDriver());

        test.get().log(Status.INFO, "Starting test: Successful Order Placement");

        loginPage.clickLoginLink();
        test.get().log(Status.INFO, "Clicked Login link");

        loginPage.enterEmail("chitturaju96@gmail.com");
        loginPage.enterPassword("chitturaju");
        test.get().log(Status.INFO, "Entered email and password");

        loginPage.clickLoginButton();
        test.get().log(Status.INFO, "Clicked Login button");

        ProductPage productPage = new ProductPage(getDriver());
        homePage.searchAndOpenProduct("Blue Jeans");
        test.get().log(Status.INFO, "Searched and opened product: Blue Jeans");

        productPage.addProductToCart();
        test.get().log(Status.INFO, "Added product to cart");

        cartPage.navigateToCart();
        test.get().log(Status.INFO, "Navigated to Cart page");

        orderPage.acceptTermsAndCheckout();
        test.get().log(Status.INFO, "Accepted terms and clicked checkout");

        orderPage.completeOrderSteps();
        test.get().log(Status.INFO, "Completed all order steps");

        String success = orderPage.getSuccessMessage();
        test.get().log(Status.INFO, "Order Success Message: " + success);

        try {
            Assert.assertEquals(success, "Your order has been successfully processed!", "Order not placed!");
            test.get().log(Status.PASS, "Order placed successfully and message validated");
        } catch (AssertionError e) {
            test.get().log(Status.FAIL, "Order placement failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 2)
    public void testOrderNumberIsGenerated() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        CartPage cartPage = new CartPage(getDriver());
        OrderPage orderPage = new OrderPage(getDriver());

        test.get().log(Status.INFO, "Starting test: Order Number Generation");

        loginPage.clickLoginLink();
        test.get().log(Status.INFO, "Clicked Login link");

        loginPage.enterEmail("chitturaju96@gmail.com");
        loginPage.enterPassword("chitturaju");
        test.get().log(Status.INFO, "Entered email and password");

        loginPage.clickLoginButton();
        test.get().log(Status.INFO, "Clicked Login button");

        ProductPage productPage = new ProductPage(getDriver());
        homePage.searchAndOpenProduct("Blue Jeans");
        test.get().log(Status.INFO, "Searched and opened product: Blue Jeans");

        productPage.addProductToCart();
        test.get().log(Status.INFO, "Added product to cart");

        cartPage.navigateToCart();
        test.get().log(Status.INFO, "Navigated to Cart page");

        orderPage.acceptTermsAndCheckout();
        test.get().log(Status.INFO, "Accepted terms and clicked checkout");

        orderPage.completeOrderSteps();
        test.get().log(Status.INFO, "Completed all order steps");

        String orderNo = orderPage.getOrderNumber();
        test.get().log(Status.INFO, "Extracted Order Number: " + orderNo);

        try {
            Assert.assertTrue(orderNo.matches("\\d+"), "Order number was not extracted correctly!");
            test.get().log(Status.PASS, "Order number extracted and verified successfully");
        } catch (AssertionError e) {
            test.get().log(Status.FAIL, "Failed to extract/verify order number: " + e.getMessage());
            throw e;
        }
    }
}
