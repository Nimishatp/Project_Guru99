package security;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Security {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() throws Exception {

        ChromeOptions options =
                new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--guest");

        HashMap<String, Object> prefs =
                new HashMap<String, Object>();

        prefs.put(
                "credentials_enable_service",
                false);

        prefs.put(
                "profile.password_manager_enabled",
                false);

        options.setExperimentalOption(
                "prefs",
                prefs);

        driver =
                new ChromeDriver(options);

        wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15));

        driver.manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(10));

        System.out.println(
                "Browser launched successfully");

        driver.get(
                "https://demo.guru99.com/Security/SEC_V1/index.php");

        Thread.sleep(1000);

        // USER ID

        WebElement userId =
                driver.findElement(
                        By.name("uid"));

        scrollToElement(userId);

        highlight(userId);

        userId.sendKeys("1303");

        Thread.sleep(1000);

        // PASSWORD

        WebElement password =
                driver.findElement(
                        By.name("password"));

        highlight(password);

        password.sendKeys("Guru99");

        Thread.sleep(1000);

        // LOGIN BUTTON

        WebElement loginBtn =
                driver.findElement(
                        By.name("btnLogin"));

        highlight(loginBtn);

        loginBtn.click();

        Thread.sleep(1000);

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("customer"));

        System.out.println(
                "Login successful");
    }

    @Test(priority = 1)
    public void homePageTest()
            throws Exception {

        WebElement body =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        By.tagName("body")));

        scrollToElement(body);

        highlight(body);

        Assert.assertTrue(
                body.getText()
                        .contains("Welcome"));

        System.out.println(
                "Home page tested successfully");

        Thread.sleep(1000);
    }

    @Test(priority = 2)
    public void balanceEnquiryMenuTest()
            throws Exception {

        driver.navigate().to(
                "https://demo.guru99.com/Security/SEC_V1/customer/Customerhomepage.php");

        Thread.sleep(1000);

        WebElement balanceMenu =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Balance Enquiry")));

        scrollToElement(balanceMenu);

        highlight(balanceMenu);

        Thread.sleep(1000);

        balanceMenu.click();

        Thread.sleep(1000);

        // PAGE VALIDATION

        Assert.assertTrue(
                driver.findElement(By.name("AccSubmit"))
                        .isDisplayed());

        System.out.println(
                "Submit button validation passed");

        // ACCOUNT FIELD

        WebElement accountField =
                driver.findElement(
                        By.name("accountno"));

        scrollToElement(accountField);

        highlight(accountField);

        Thread.sleep(1000);

        accountField.sendKeys("3309");

        Thread.sleep(1000);

        Assert.assertTrue(
                accountField.getAttribute("value")
                        .contains("3309"));

        System.out.println(
                "Account number entered successfully");

        // SUBMIT BUTTON

        WebElement submitButton =
                driver.findElement(
                        By.name("AccSubmit"));

        scrollToElement(submitButton);

        highlight(submitButton);

        Thread.sleep(1000);

        Assert.assertTrue(
                submitButton.isDisplayed());

        Assert.assertTrue(
                submitButton.isEnabled());

        System.out.println(
                "Submit button validation passed");

        submitButton.click();

        Thread.sleep(1000);

        // FINAL VALIDATION

        WebElement body =
                driver.findElement(
                        By.tagName("body"));

        scrollToElement(body);

        highlight(body);

        Assert.assertTrue(
                body.isDisplayed());

        System.out.println(
                "Balance details displayed successfully");

        System.out.println(
                "Balance Enquiry menu tested successfully");

        Thread.sleep(1000);
    }

    @Test(priority = 3)
    public void miniStatementMenuTest()
            throws Exception {

        driver.navigate().to(
                "https://demo.guru99.com/Security/SEC_V1/customer/Customerhomepage.php");

        Thread.sleep(1000);

        WebElement miniStatementMenu =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Mini Statement")));

        scrollToElement(miniStatementMenu);

        highlight(miniStatementMenu);

        Thread.sleep(1000);

        miniStatementMenu.click();

        Thread.sleep(1000);

        // PAGE VALIDATION

        Assert.assertTrue(
                driver.findElement(By.name("AccSubmit"))
                        .isDisplayed());

        System.out.println(
                "Submit button validation passed");

        // ACCOUNT FIELD

        WebElement accountField =
                driver.findElement(
                        By.name("accountno"));

        scrollToElement(accountField);

        highlight(accountField);

        Thread.sleep(1000);

        accountField.sendKeys("3309");

        Thread.sleep(1000);

        Assert.assertTrue(
                accountField.getAttribute("value")
                        .contains("3309"));

        System.out.println(
                "Account number entered successfully");

        // SUBMIT BUTTON

        WebElement submitButton =
                driver.findElement(
                        By.name("AccSubmit"));

        scrollToElement(submitButton);

        highlight(submitButton);

        Thread.sleep(1000);

        Assert.assertTrue(
                submitButton.isDisplayed());

        Assert.assertTrue(
                submitButton.isEnabled());

        System.out.println(
                "Submit button validation passed");

        submitButton.click();

        Thread.sleep(1000);

        // FINAL VALIDATION

        WebElement body =
                driver.findElement(
                        By.tagName("body"));

        scrollToElement(body);

        highlight(body);

        Assert.assertTrue(
                body.isDisplayed());

        System.out.println(
                "Mini statement displayed successfully");

        System.out.println(
                "Mini Statement menu tested successfully");

        Thread.sleep(1000);
    }

    @Test(priority = 4)
    public void contactPageTest()
            throws Exception {

        driver.navigate().to(
                "https://demo.guru99.com/Security/SEC_V1/customer/Customerhomepage.php");

        Thread.sleep(1000);

        WebElement contactMenu =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Contact Us")));

        scrollToElement(contactMenu);

        highlight(contactMenu);

        Thread.sleep(1000);

        contactMenu.click();

        Thread.sleep(1000);

        Assert.assertTrue(
                driver.getTitle()
                        .contains("Contact"));

        System.out.println(
                "Contact page opened successfully");

        // NAME FIELD

        WebElement nameField =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        By.name("name")));

        scrollToElement(nameField);

        highlight(nameField);

        nameField.clear();

        nameField.sendKeys(
                "Nimisha");

        Thread.sleep(1000);

        Assert.assertEquals(
                nameField.getAttribute("value"),
                "Nimisha");

        System.out.println(
                "Name validation passed");

        // EMAIL FIELD

        WebElement emailField =
                driver.findElement(
                        By.name("emailid"));

        highlight(emailField);

        emailField.clear();

        emailField.sendKeys(
                "nimisha@gmail.com");

        Thread.sleep(1000);

        Assert.assertEquals(
                emailField.getAttribute("value"),
                "nimisha@gmail.com");

        System.out.println(
                "Email validation passed");

        // MOBILE FIELD

        WebElement mobileField =
                driver.findElement(
                        By.xpath("/html/body/table/tbody/tr/td/table/tbody/tr[8]/td[2]/input"));

        scrollToElement(mobileField);

        highlight(mobileField);

        mobileField.clear();

        mobileField.sendKeys("9876543210");

        Thread.sleep(1000);

        Assert.assertEquals(
                mobileField.getAttribute("value"),
                "9876543210");

        System.out.println(
                "Mobile number validation passed");

        // MESSAGE FIELD

        WebElement messageField =
                driver.findElement(
                        By.name("addr"));

        scrollToElement(messageField);

        messageField.click();

        highlight(messageField);

        messageField.sendKeys("Hello world");

        Thread.sleep(1000);

        System.out.println(
                "Value: "
                        + messageField.getAttribute("value"));

        // SUBMIT BUTTON

        WebElement submitButton =
                driver.findElement(
                        By.name("sub"));

        scrollToElement(submitButton);

        highlight(submitButton);

        Thread.sleep(1000);

        Assert.assertTrue(
                submitButton.isDisplayed());

        Assert.assertTrue(
                submitButton.isEnabled());

        System.out.println(
                "Submit button validation passed");

        submitButton.click();

        Thread.sleep(1000);

        WebElement body =
                driver.findElement(
                        By.tagName("body"));

        highlight(body);

        Assert.assertTrue(
                body.isDisplayed());

        System.out.println(
                "Contact form submitted successfully");

        Thread.sleep(1000);
    }

    @Test(priority = 5)
    public void logoutMenuTest()
            throws Exception {

        driver.navigate().to(
                "https://demo.guru99.com/Security/SEC_V1/customer/Customerhomepage.php");

        Thread.sleep(1000);

        WebElement logoutMenu =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Log out")));

        scrollToElement(logoutMenu);

        highlight(logoutMenu);

        Thread.sleep(1000);

        logoutMenu.click();

        Thread.sleep(1000);

        try {

            Alert alert =
                    driver.switchTo().alert();

            System.out.println(
                    "Alert message: "
                            + alert.getText());

            alert.accept();

            System.out.println(
                    "Logout alert accepted");

        }

        catch (Exception e) {

            System.out.println(
                    "No alert present");
        }

        Thread.sleep(1000);

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("index"));

        System.out.println(
                "Logout tested successfully");

        Thread.sleep(1000);
    }

    public void highlight(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].style.border='2px solid red';",
                element);
    }

    public void scrollToElement(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth',block:'center'});",
                element);
    }

    @AfterClass
    public void tearDown()
            throws Exception {

        Thread.sleep(1000);

        driver.quit();

        System.out.println(
                "Browser closed successfully");
    }
}