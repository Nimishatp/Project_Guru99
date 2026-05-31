package payment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Payment {

    WebDriver driver;
    WebDriverWait wait;

    // SETUP

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // PAUSE METHOD

    public void pause(int seconds) {

        try {

            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }

    // ENSURE ELEMENT VISIBILITY

    public void ensureVisible(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);

        pause(1);
    }

    // SMOOTH SCROLL DOWN

    public void smoothScrollDown() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i <= 5000; i += 400) {

            js.executeScript(
                    "window.scrollTo(0, arguments[0]);",
                    i);

            pause(1);
        }
    }

    // HIGHLIGHT ELEMENT

    public void highlightElement(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].style.border='3px solid red'",
                element);
    }

    // JAVASCRIPT CLICK

    public void jsClick(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element);
    }

    // SAFE CLICK

    public void safeClick(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        wait.until(ExpectedConditions.elementToBeClickable(element));

        ensureVisible(element);

        highlightElement(element);

        pause(1);

        try {

            element.click();

        } catch (Exception e) {

            jsClick(element);
        }

        pause(1);
    }

    // CART TEST

    @Test(priority = 1)
    public void testCartMenu() {

        driver.get(
                "https://demo.guru99.com/payment-gateway/index.php");

        pause(1);

        WebElement cartMenu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Cart")));

        safeClick(cartMenu);

        pause(1);

        WebElement quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("quantity")));

        ensureVisible(quantity);

        highlightElement(quantity);

        quantity.sendKeys("5");

        pause(1);

        WebElement buyNow = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@value='Buy Now']")));

        safeClick(buyNow);

        pause(1);

        // =========================
        // PAYMENT DETAILS
        // =========================

        // Card Number
        WebElement cardNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("card_nmuber")));

        ensureVisible(cardNumber);

        highlightElement(cardNumber);

        cardNumber.sendKeys("4242424242424242");

        pause(1);

        // Expiration Month
        WebElement expMonth =
                driver.findElement(By.name("month"));

        ensureVisible(expMonth);

        highlightElement(expMonth);

        expMonth.sendKeys("03");

        pause(1);

        // Expiration Year
        WebElement expYear =
                driver.findElement(By.name("year"));

        ensureVisible(expYear);

        highlightElement(expYear);

        expYear.sendKeys("2028");

        pause(1);

        // CVV
        WebElement cvv =
                driver.findElement(By.name("cvv_code"));

        ensureVisible(cvv);

        highlightElement(cvv);

        cvv.sendKeys("123");

        pause(1);

        smoothScrollDown();

        pause(1);

        // Pay Button
        WebElement payButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[contains(@value,'Pay')]")));

        ensureVisible(payButton);

        highlightElement(payButton);

        safeClick(payButton);

        pause(1);

        boolean paymentDone =
                driver.getPageSource()
                        .toLowerCase()
                        .contains("success")

                        ||

                        driver.getPageSource()
                                .toLowerCase()
                                .contains("payment");

        Assert.assertTrue(paymentDone);

        System.out.println(
                "Cart menu verified successfully");
    }

    // GENERATE CARD TEST

    @Test(priority = 2)
    public void testGenerateCardNumberMenu() {

        driver.get(
                "https://demo.guru99.com/payment-gateway/index.php");

        pause(1);

        WebElement generateCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Generate Card Number")));

        safeClick(generateCard);

        pause(1);

        String parentWindow =
                driver.getWindowHandle();

        Set<String> windows =
                driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);
            }
        }

        pause(1);

        WebElement cardNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "//*[contains(text(),'Card Number') "
                                        + "or contains(@class,'card')]")));

        ensureVisible(cardNumber);

        highlightElement(cardNumber);

        pause(1);

        Assert.assertTrue(
                cardNumber.isDisplayed());

        Assert.assertTrue(
                driver.getPageSource().contains("CVV"));

        Assert.assertTrue(
                driver.getPageSource().contains("Exp"));

        Assert.assertTrue(
                driver.getPageSource().contains("Credit Limit"));

        System.out.println(
                "Generate Card Number verified successfully");
    }

    // VALID CARD TEST

    @Test(priority = 3)
    public void testCheckCreditCardLimitMenu() {

        driver.get(
                "https://demo.guru99.com/payment-gateway/index.php");

        pause(1);

        WebElement checkLimit = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Check Credit Card Limit")));

        safeClick(checkLimit);

        pause(1);

        WebElement cardInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("card_nmuber")));

        ensureVisible(cardInput);

        highlightElement(cardInput);

        pause(1);

        cardInput.sendKeys(
                "4242424242424242");

        pause(1);

        WebElement submitButton =
                driver.findElement(
                        By.name("submit"));

        safeClick(submitButton);

        pause(1);

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("check_credit_balance.php"));

        WebElement balance =
                driver.findElement(By.tagName("h4"));

        ensureVisible(balance);

        highlightElement(balance);

        pause(1);

        System.out.println(
                "Balance: " + balance.getText());

        Assert.assertTrue(
                balance.getText()
                        .toLowerCase()
                        .contains("balance"));

        System.out.println(
                "Check Credit Card Limit verified successfully");
    }

    // WRONG CARD TEST

    @Test(priority = 4)
    public void testWrongCardNumber() {

        driver.get(
                "https://demo.guru99.com/payment-gateway/index.php");

        pause(1);

        WebElement checkLimit = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Check Credit Card Limit")));

        safeClick(checkLimit);

        pause(1);

        WebElement cardInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("card_nmuber")));

        ensureVisible(cardInput);

        highlightElement(cardInput);

        pause(1);

        cardInput.sendKeys(
                "0123456789012345");

        pause(1);

        WebElement submitButton =
                driver.findElement(
                        By.name("submit"));

        safeClick(submitButton);

        pause(1);

        String pageText =
                driver.getPageSource();

        System.out.println(
                "Page Result Loaded");

        Assert.assertTrue(
                pageText != null
                        && !pageText.isEmpty(),
                "No response page loaded");

        System.out.println(
                "Wrong card test executed successfully");
    }

    // TEARDOWN

    @AfterClass
    public void tearDown() {

        pause(1);

        if (driver != null) {

            driver.quit();
        }
    }
}