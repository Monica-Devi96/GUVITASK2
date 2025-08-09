package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class OrderPage {
    WebDriver driver;
    WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

   
    private By termsCheckbox = By.id("termsofservice");
    private By checkoutButton = By.id("checkout");

    private By billingContinue = By.xpath("//input[@onclick='Billing.save()']");
    private By shippingContinue = By.xpath("//input[@onclick='Shipping.save()']");
    private By shippingMethodContinue = By.xpath("//input[@onclick='ShippingMethod.save()']");
    private By paymentMethodContinue = By.xpath("//input[@onclick='PaymentMethod.save()']");
    private By paymentInfoContinue = By.xpath("//input[@onclick='PaymentInfo.save()']");
    private By confirmOrderButton = By.xpath("//input[@onclick='ConfirmOrder.save()']");

    private By successMessage = By.cssSelector("div.title strong");
    
    public void acceptTermsAndCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox)).click();
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public void completeOrderSteps() {
        wait.until(ExpectedConditions.elementToBeClickable(billingContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(shippingContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(shippingMethodContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(paymentInfoContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton)).click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).getText();
    }

    public String getOrderNumber() {
        WebElement orderElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.details li")));
        String fullText = orderElement.getText(); 
        
        // Extract number
        String orderNumber = fullText.replaceAll("[^0-9]", "");
        return orderNumber;
    }

}
