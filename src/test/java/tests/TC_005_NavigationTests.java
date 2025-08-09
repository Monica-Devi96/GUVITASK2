package tests;

import base.ProjectSpecificationMethods;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import pages.NavigationPage;

public class TC_005_NavigationTests extends ProjectSpecificationMethods {

    @Test(priority = 1)
    public void testBrowseCategory() {
        test.get().log(Status.INFO, "Starting category navigation test");

        NavigationPage nav = new NavigationPage(getDriver());

        nav.clickCategory("Computers");
        test.get().log(Status.INFO, "Clicked on 'Computers' category");

        String currentUrl = nav.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/computers"),
                "URL does not contain '/computers' after clicking Computers");
        test.get().log(Status.PASS, "Navigated to Computers category successfully");

        getDriver().navigate().back();
        test.get().log(Status.INFO, "Navigated back to home");

        nav.clickCategory("Electronics");
        test.get().log(Status.INFO, "Clicked on 'Electronics' category");

        String electronicsUrl = nav.getCurrentUrl();
        Assert.assertTrue(electronicsUrl.contains("/electronics"),
                "URL does not contain '/electronics' after clicking Electronics");
        test.get().log(Status.PASS, "Navigated to Electronics category successfully");
    }

    @Test(priority = 2)
    public void testBuildYourOwnCheapComputerDetails() {
        test.get().log(Status.INFO, "Starting product detail test for 'Build Your Own Cheap Computer'");

        NavigationPage nav = new NavigationPage(getDriver());

        nav.clickCategory("Computers");
        test.get().log(Status.INFO, "Clicked on 'Computers' category");

        nav.clickSubcategoryImage("Desktops");
        test.get().log(Status.INFO, "Clicked on 'Desktops' subcategory");

        nav.clickBuildYourOwnCheapComputerProduct();
        test.get().log(Status.INFO, "Opened 'Build Your Own Cheap Computer' product page");

        if (nav.isProductDescriptionDisplayed()) {
            test.get().log(Status.PASS, "✅ Product description is available.");
        } else {
            test.get().log(Status.FAIL, "❌ Product description is not displayed.");
            Assert.fail("❌ Product description is not displayed.");
        }

        if (nav.isProductImageDisplayed()) {
            test.get().log(Status.PASS, "✅ Product image is available.");
        } else {
            test.get().log(Status.FAIL, "❌ Product image is not displayed.");
            Assert.fail("❌ Product image is not displayed.");
        }

        nav.scrollToPrice();
        test.get().log(Status.INFO, "Scrolled to product price section");

        if (nav.isProductPriceDisplayed()) {
            test.get().log(Status.PASS, "✅ Product price is available.");
        } else {
            test.get().log(Status.FAIL, "❌ Product price is not displayed.");
            Assert.fail("❌ Product price is not displayed.");
        }
    }

    @Test(priority = 3)
    public void testHomeNavigation() {
        test.get().log(Status.INFO, "Starting test for Home navigation");

        NavigationPage nav = new NavigationPage(getDriver());

        nav.clickCategory("Computers");
        test.get().log(Status.INFO, "Clicked on 'Computers' category");

        nav.clickSubcategoryImage("Desktops");
        test.get().log(Status.INFO, "Clicked on 'Desktops' subcategory");

        nav.clickHomeLink();
        test.get().log(Status.INFO, "Clicked on 'Home' link");

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://demowebshop.tricentis.com/"));

        String actualUrl = nav.getCurrentUrl();
        Assert.assertEquals(actualUrl, "https://demowebshop.tricentis.com/", "Failed to navigate to Home page.");
        test.get().log(Status.PASS, "Successfully navigated to Home page");
    }

    @Test(priority = 4)
    public void testNavbarNavigation() {
        test.get().log(Status.INFO, "Starting test for navbar navigation");

        NavigationPage nav = new NavigationPage(getDriver());

        nav.clickCartLink();
        test.get().log(Status.INFO, "Clicked on 'Shopping cart' link");
        Assert.assertTrue(nav.getCurrentUrl().contains("/cart"), "Cart page not loaded");
        test.get().log(Status.PASS, "Successfully navigated to Cart page");

        nav.clickCategory("Books");
        test.get().log(Status.INFO, "Clicked on 'Books' category");
        Assert.assertTrue(nav.getCurrentUrl().contains("/books"), "Books page not loaded");
        test.get().log(Status.PASS, "Successfully navigated to Books page");

        nav.clickCategory("Jewelry");
        test.get().log(Status.INFO, "Clicked on 'Jewelry' category");
        Assert.assertTrue(nav.getCurrentUrl().contains("/jewelry"), "Jewelry page not loaded");
        test.get().log(Status.PASS, "Successfully navigated to Jewelry page");

        nav.clickCategory("Gift Cards");
        test.get().log(Status.INFO, "Clicked on 'Gift Cards' category");
        Assert.assertTrue(nav.getCurrentUrl().contains("/gift-cards"), "Gift Cards page not loaded");
        test.get().log(Status.PASS, "Successfully navigated to Gift Cards page");
    }
}
