package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

	private WebDriver driver;
	private WebDriverWait wait;


	private By emailInput = By.id("Email");
	private By passwordInput = By.id("Password");
	private By loginBtn = By.xpath("//input[@value='Log in']");
	private By accountEmail = By.className("account");
	private By errorMessage = By.xpath("//div[@class='validation-summary-errors']//li");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	public void clickLoginLink() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By loginLinkLocator = By.cssSelector("a.ico-login");

		WebElement loginLink = wait.until(ExpectedConditions.presenceOfElementLocated(loginLinkLocator));
		wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
	}

	public LoginPage enterEmail(String value) {
		WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
		emailField.clear();
		emailField.sendKeys(value);
		return this;
	}

	public LoginPage enterPassword(String value) {
		WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
		passField.clear();
		passField.sendKeys(value);
		return this;
	}

	public LoginPage clickLoginButton() {
		wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
		return this;
	}

	public boolean isLoginSuccessful() {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(accountEmail));
			return driver.findElement(accountEmail).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public String getErrorMessage() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
		} catch (TimeoutException e) {
			return "Error message not displayed in time.";
		}
	}

}
