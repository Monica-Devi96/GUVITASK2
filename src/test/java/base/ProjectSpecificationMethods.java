package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.*;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ExtentManager;

import java.io.File;
import java.io.InputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Properties;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ProjectSpecificationMethods {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static Properties prop;
    protected static ExtentReports extent;
    protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod(alwaysRun = true)
    @org.testng.annotations.Parameters("browser")
    public void setUpReport(@org.testng.annotations.Optional("chrome") String browser, Method method) {
        loadProperties();
        launchBrowser(browser);
        loadURL();

        if (extent == null) {
            extent = ExtentManager.getInstance();
        }
        createTest(method.getName());
    }


    public void loadProperties() {
        try {
            prop = new Properties();
            InputStream fis = getClass().getClassLoader().getResourceAsStream("config.properties");
            if (fis == null)
                throw new RuntimeException("config.properties not found.");
            prop.load(fis);
        } catch (Exception e) {
            System.out.println("Failed to load config.properties: " + e.getMessage());
        }
    }

    public void launchBrowser(String browser) {
        WebDriver localDriver;
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                localDriver = new ChromeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                localDriver = new FirefoxDriver();
                break;
            case "edge":
                System.setProperty("webdriver.edge.driver", "C:\\drivers\\msedgedriver.exe");
                localDriver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }
        localDriver.manage().window().maximize();
        localDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.set(localDriver);
    }

    public void loadURL() {
        String url = prop.getProperty("url");
        if (url != null) {
            getDriver().get(url);
        } else {
            throw new RuntimeException("URL not specified in config.properties");
        }
    }

    public void createTest(String testName) {
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
    }

    public String takeScreenshot(String testName) {
        File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
        String path = "test-output/screenshots/" + testName + ".png";
        try {
            FileUtils.copyFile(src, new File(path));
        } catch (IOException e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
        return path;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (test.get() != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                String screenshotPath = takeScreenshot(result.getName());
                test.get().fail("❌ Test Failed: " + result.getThrowable().getMessage())
                        .addScreenCaptureFromPath(screenshotPath);
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                test.get().pass("✅ Test Passed");
            } else {
                test.get().skip("⚠️ Test Skipped");
            }
        }

        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }

        if (extent != null) {
            extent.flush();
        }
    }
}
