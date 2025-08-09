package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class RegisterPage {

    WebDriver driver;
    WebDriverWait wait;

    private By genderMale = By.id("gender-male");
    private By genderFemale = By.id("gender-female");
    private By firstNameField = By.id("FirstName");
    private By lastNameField = By.id("LastName");
    private By emailField = By.id("Email");
    private By passwordField = By.id("Password");
    private By confirmPasswordField = By.id("ConfirmPassword");
    private By registerButton = By.id("register-button");

    private By successMessage = By.className("result");
    private By errorSummary = By.cssSelector(".validation-summary-errors li");
    private By firstNameError = By.xpath("//span[@data-valmsg-for='FirstName']/span");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public RegisterPage selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            wait.until(ExpectedConditions.elementToBeClickable(genderMale)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(genderFemale)).click();
        }
        return this;
    }

    public RegisterPage enterFirstName(String fname) {
        WebElement first = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        first.clear();
        first.sendKeys(fname);
        return this;
    }

    public RegisterPage enterLastName(String lname) {
        WebElement last = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField));
        last.clear();
        last.sendKeys(lname);
        return this;
    }

    public RegisterPage enterEmail(String emailVal) {
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        email.clear();
        email.sendKeys(emailVal);
        return this;
    }

    public RegisterPage enterPassword(String pass) {
        WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        pwd.clear();
        pwd.sendKeys(pass);
        return this;
    }

    public RegisterPage enterConfirmPassword(String pass) {
        WebElement cpwd = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField));
        cpwd.clear();
        cpwd.sendKeys(pass);
        return this;
    }

    public RegisterPage clickRegisterButton() {
        try {
            driver.findElement(firstNameField).click();
            driver.findElement(lastNameField).click();
            Thread.sleep(500);
        } catch (Exception ignored) {}

        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();

        try {
            Thread.sleep(1000); // Allow JS to process
        } catch (InterruptedException ignored) {}

        return this;
    }

    public boolean isRegistrationSuccessful() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getRegistrationSuccessMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).getText();
        } catch (TimeoutException e) {
            return "No success message displayed.";
        }
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorSummary)).getText();
        } catch (TimeoutException e) {
            return "No error message displayed.";
        }
    }

    public String getFirstNameError() {
        try {
            WebElement error = wait.until(ExpectedConditions.presenceOfElementLocated(firstNameError));
            String msg = error.getText().trim();
            return msg.isEmpty() ? "No error message displayed." : msg;
        } catch (Exception e) {
            return "No error message displayed.";
        }
    }
}
