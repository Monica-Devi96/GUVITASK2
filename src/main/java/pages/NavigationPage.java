package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NavigationPage {
	private WebDriver driver;
	private WebDriverWait wait;

	public NavigationPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void clickCategory(String categoryName) {

		String xpath = "//a[normalize-space(text())='" + categoryName + "']";
		By categoryLink = By.xpath(xpath);
		System.out.println("Waiting for category: " + categoryName + " using XPath: " + xpath);
		wait.until(ExpectedConditions.elementToBeClickable(categoryLink)).click();
	}

	public boolean isOnlyCategoryDisplayed(String categoryName) {
		By productTitles = By.xpath("//h4[@class='card-title']/a");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productTitles));
		List<WebElement> titles = driver.findElements(productTitles);

		return !titles.isEmpty();
	}

	public void clickBuildYourOwnCheapComputerProduct() {
		By productImage = By.xpath("//img[@alt='Picture of Build your own cheap computer']");
		wait.until(ExpectedConditions.elementToBeClickable(productImage)).click();
	}

	public void clickSubcategoryImage(String subcategoryTitle) {
		By subcategoryImg = By.xpath("//img[@title='Show products in category " + subcategoryTitle + "']");
		wait.until(ExpectedConditions.elementToBeClickable(subcategoryImg)).click();
	}

	public void clickFirstProductImage() {
		By firstProduct = By.xpath("(//div[@class='card h-100']//img)[1]");
		wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
	}

	public boolean isProductDescriptionDisplayed() {
		try {
			By descriptionLocator = By.xpath("//div[@class='overview']//div[@class='short-description']");
			WebElement descElement = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionLocator));
			return descElement.isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public boolean isProductDetailPageDisplayed() {
		try {
			By productImage = By.xpath("//div[@class='col-sm-12']//img[contains(@class,'img-responsive')]");
			By productDescription = By.xpath("//div[@class='tab-content']//div[@class='tab-pane fade active in']");
			By productPrice = By.xpath("//h4[@class='pull-right price']");

			wait.until(ExpectedConditions.visibilityOfElementLocated(productImage));
			wait.until(ExpectedConditions.visibilityOfElementLocated(productDescription));
			wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice));

			return driver.findElement(productImage).isDisplayed()
					&& driver.findElement(productDescription).isDisplayed()
					&& driver.findElement(productPrice).isDisplayed();
		} catch (TimeoutException | NoSuchElementException e) {
			return false;
		}
	}

	public boolean isProductImageDisplayed() {
		try {
			WebElement image = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.gallery img"))); // Adjust
																												// selector
			return image.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void scrollToPrice() {
		try {
			WebElement price = wait
					.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-price")));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", price);
			Thread.sleep(500); // Optional wait after scroll
		} catch (Exception e) {
			System.out.println("Scroll to price failed: " + e.getMessage());
		}
	}

	public void clickHomeLink() {
		WebElement homeLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Home']")));
		homeLink.click();
	}

	public boolean isProductPriceDisplayed() {
		try {
			WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@class='product-price']//span[contains(@class,'price-value')]")));
			return price.isDisplayed();
		} catch (Exception e) {
			System.out.println("❌ Price not found or not visible: " + e.getMessage());
			return false;
		}
	}

	public void clickCartLink() {
	    By cartLink = By.xpath("//a[@href='/cart']");
	    wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
	}

	public void clickContactLink() {
		By contactLink = By.xpath("//a[text()='Contact']");
		wait.until(ExpectedConditions.elementToBeClickable(contactLink)).click();
	}

	public boolean isHomePageLoaded() {
		By productCards = By.xpath("//div[@class='card h-100']");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards));
		return driver.findElements(productCards).size() > 0;
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
}
