package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.beans.Transient;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.openqa.selenium.WebElement;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */
    @Test
    public void testCase01() {
        driver.get("https://www.flipkart.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button._2KpZ6l._2doB4z")));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No login popup appeared.");
        }
        Wrappers.searchResult(driver, "Washing Machine");
        List<WebElement> ratingElements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//span[contains(@id,'productRating')]/div[text()<=4.0]")));

        System.out.println("Products with rating <= 4.0: " + ratingElements.size());
    }

    @Test
    public void testCase02() {
        driver.get("https://www.google.com");
        driver.get("https://www.flipkart.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button._2KpZ6l._2doB4z")));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No login popup appeared.");
        }

        Wrappers.searchResult(driver, "iPhone");
        List<WebElement> products = wait
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='ZFwe0M row']")));
        for (WebElement product : products) {
            List<WebElement> discountElements = product.findElements(By.xpath(".//span[contains(text(),'% off')]"));
            if (!discountElements.isEmpty()) {
                WebElement discountElement = discountElements.get(0);
                String discountText = discountElement.getText();
                int discount = Integer.parseInt(discountText.replace("% off", "").trim());
                if (discount > 17) {
                    WebElement title = product.findElement(By.xpath(".//div[contains(text(),'Apple iPhone')]"));
                    System.out.println("Title: " + title.getText());
                    System.out.println("Discount: " + discount + "%");
                    System.out.println("-----------------------------------");
                }
            }
        }
    }

    @Test
    public void testCase03() {
        driver.get("https://www.google.com");
        driver.get("https://www.flipkart.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement closeBtn = wait
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector("button._2kpZ61._2doB4z")));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No login popup appeared.");
        }
        Wrappers.searchResult(driver, "Coffee Mug");
        WebElement fourStarFilter = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'4')]")));
        fourStarFilter.click();
        List<WebElement> parentProduct2 = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='RGLWAk']"))));
        Wrappers.getNProduct(driver, parentProduct2, 5);
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}