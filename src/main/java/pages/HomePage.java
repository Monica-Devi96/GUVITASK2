package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage {

	WebDriver driver;
	WebDriverWait wait;

	private By registerLink = By.className("ico-register");
	private By loginLink = By.className("ico-login");
	private By searchBox = By.id("small-searchterms");
	private By searchButton = By.cssSelector("input.button-1.search-box-button");
	private By firstProductLink = By.cssSelector("h2.product-title > a");

	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	public RegisterPage clickRegisterLink() {
		wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
		return new RegisterPage(driver);
	}

	public LoginPage clickLoginLink() {
		wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
		return new LoginPage(driver);
	}

	public void searchAndOpenProduct(String productName) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).clear();
		driver.findElement(searchBox).sendKeys(productName);
		driver.findElement(searchButton).click();

		wait.until(ExpectedConditions.elementToBeClickable(firstProductLink)).click();
	}

	
	public void addFirstProductToCart() {
		WebElement firstProduct = wait
				.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".product-item .product-title a")));
		firstProduct.click();

		WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button-4")));
		addToCartBtn.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".bar-notification.success")));
	}
	 public boolean isLogoutLinkVisible() {
	        try {
	            return driver.findElement(By.className("ico-logout")).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isLoginLinkVisible() {
	        try {
	            return driver.findElement(By.className("ico-login")).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public void clickLogoutLink() {
	        driver.findElement(By.className("ico-logout")).click();
	    }
	}
