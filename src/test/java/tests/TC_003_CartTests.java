package tests;

import base.ProjectSpecificationMethods;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;
import utils.Utility;

import java.util.List;

public class TC_003_CartTests extends ProjectSpecificationMethods {

    @DataProvider(name = "cartData")
    public Object[][] cartTestData() {
        String filePath = "src/test/resources/testdata/CartData.xlsx";
        return Utility.readExcel(filePath, "Sheet1");
    }

    public void performLogin(String email, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.clickLoginLink();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        test.get().log(Status.INFO, "Login successful for user: " + email);
    }

    @Test(priority = 1, dataProvider = "cartData", description = "TC-001: Add two products and verify both are in cart")
    public void testAddAndVerifyProducts(String product1, String product2) {
        createTest("Add & Verify Products in Cart - " + product1 + ", " + product2);

        try {
            performLogin("chitturaju@example.com", "chitturaju");

            HomePage homePage = new HomePage(getDriver());
            ProductPage productPage = new ProductPage(getDriver());

            homePage.searchAndOpenProduct(product1);
            productPage.addProductToCart();

            homePage.searchAndOpenProduct(product2);
            productPage.addProductToCart();
            productPage.goToShoppingCart();

            CartPage cartPage = new CartPage(getDriver());
            cartPage.waitForCartToLoad();
            List<String> cartTitles = cartPage.getCartProductTitles();

            Assert.assertTrue(cartTitles.contains(product1), product1 + " not found in cart");
            Assert.assertTrue(cartTitles.contains(product2), product2 + " not found in cart");

            test.get().log(Status.PASS, "✅ Both products added and verified in cart: " + product1 + ", " + product2);
        } catch (Exception e) {
            test.get().log(Status.FAIL, "❌ Error in adding/verifying products: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 2, dataProvider = "cartData", description = "TC-002: Remove all products and verify cart is empty")
    public void testRemoveAllAndVerifyCartIsEmpty(String product1, String product2) {
        createTest("Remove All Products from Cart and Verify");

        try {
            performLogin("chitturaju@example.com", "chitturaju");

            CartPage cartPage = new CartPage(getDriver());
            cartPage.navigateToCart();

            // First check if cart is already empty
            if (cartPage.isCartEmpty()) {
                test.get().log(Status.PASS, "✅ Cart is already empty. No action required.");
                return; // Test passes here
            }

            // If cart is not empty, remove all products
            cartPage.removeAllProducts();

            Assert.assertTrue(cartPage.isCartEmpty(), "❌ Cart is not empty after removal");

            test.get().log(Status.PASS, "✅ Cart is empty after removing all products");
        } catch (Exception e) {
            test.get().log(Status.FAIL, "❌ Error removing products: " + e.getMessage());
            throw e;
        }
    }

}
