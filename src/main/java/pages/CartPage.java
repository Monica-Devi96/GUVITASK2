package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {
	private WebDriver driver;
	private WebDriverWait wait;

	private By productTitleSelector = By.cssSelector("td.product a");
	private By cartLink = By.cssSelector("a[href='/cart']");
	private By removeCheckbox = By.cssSelector("input[name^='removefromcart']");
	private By updateCartButton = By.name("updatecart");
	private By cartTable = By.cssSelector("table.cart");

	public CartPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void navigateToCart() {
		wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
		waitForCartToLoad();
	}

	public void waitForCartToLoad() {
		wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(cartTable),
				ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("div.order-summary-content"),
						"Your Shopping Cart is empty!")));
	}

	public boolean isProductInCart(String productName) {
		waitForCartToLoad(); // Ensure cart is fully loaded
		List<WebElement> productTitles = driver.findElements(productTitleSelector);
		for (WebElement title : productTitles) {
			String actualTitle = title.getText().trim();
			System.out.println("Found product in cart: " + actualTitle);
			if (actualTitle.equalsIgnoreCase(productName)) {
				return true;
			}
		}
		return false;
	}

	public List<String> getCartProductTitles() {
	    waitForCartToLoad(); // Ensure cart is fully loaded
	    List<String> titles = new ArrayList<>();
	    
	    List<WebElement> productLinks = driver.findElements(productTitleSelector);
	    for (WebElement link : productLinks) {
	        String name = link.getText().trim();
	        if (!name.isEmpty()) {
	            titles.add(name);
	            System.out.println("✅ Found product in cart: " + name); 
	        }
	    }
	    
	    return titles;
	}

	public boolean isCartEmpty() {
	    try {
	        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.order-summary-content"))).getText();
	        return message.contains("Your Shopping Cart is empty!");
	    } catch (Exception e) {
	        return false;
	    }
	}

	public void removeAllProducts() {
		waitForCartToLoad(); 
		List<WebElement> checkboxes = driver.findElements(removeCheckbox);
		for (WebElement checkbox : checkboxes) {
			if (!checkbox.isSelected()) {
				checkbox.click();
			}
		}
		driver.findElement(updateCartButton).click();
		wait.until(ExpectedConditions.invisibilityOfAllElements(checkboxes)); // Wait for update
	}
}
