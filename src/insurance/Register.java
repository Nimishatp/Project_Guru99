package insurance;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Register {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-notifications");

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void openRegisterPage() {

        driver.get(
                "https://demo.guru99.com/insurance/v1/index.php");

        driver.findElement(
                By.linkText("Register"))
                .click();

        System.out.println(
                "\nRegistration Page Opened");
    }

    @Test(priority = 1)
    public void verifyEmptyFirstName()
            throws InterruptedException {

        System.out.println(
                "Testing Empty First Name");

        driver.findElement(
                By.id("user_surname"))
                .sendKeys("Mohan");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        String pageSource =
                driver.getPageSource();

        if (pageSource.contains("Firstname")
                || pageSource.contains("prohibited")) {

            System.out.println(
                    "PASS : Empty First Name validation working");
        }
    }

    @Test(priority = 2)
    public void verifyInvalidEmail()
            throws InterruptedException {

        System.out.println(
                "Testing Invalid Email");

        WebElement email =
                driver.findElement(
                        By.id(
                                "user_user_detail_attributes_email"));

        email.sendKeys("invalidemail");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        String currentUrl =
                driver.getCurrentUrl();

        if (currentUrl.contains("register")) {

            System.out.println(
                    "PASS : Invalid email detected");
        }
    }

    @Test(priority = 3)
    public void verifyEmptyPassword()
            throws InterruptedException {

        System.out.println(
                "Testing Empty Password");

        driver.findElement(
                By.id("user_firstname"))
                .sendKeys("Nimisha");

        driver.findElement(
                By.id("user_surname"))
                .sendKeys("Mohan");

        driver.findElement(
                By.id("user_phone"))
                .sendKeys("9876543210");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_email"))
                .sendKeys("nimisha123@gmail.com");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        if (driver.getCurrentUrl()
                .contains("register")) {

            System.out.println(
                    "PASS : Empty password validation working");
        }
    }

    @Test(priority = 4)
    public void verifyPasswordMismatch()
            throws InterruptedException {

        System.out.println(
                "Testing Password Mismatch");

        driver.findElement(
                By.id("user_firstname"))
                .sendKeys("Nimisha");

        driver.findElement(
                By.id("user_surname"))
                .sendKeys("Mohan");

        driver.findElement(
                By.id("user_phone"))
                .sendKeys("9876543210");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_email"))
                .sendKeys("nimisha123@gmail.com");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_password"))
                .sendKeys("Nimisha@123");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_password_confirmation"))
                .sendKeys("WrongPassword");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        if (driver.getPageSource()
                .contains("Password")) {

            System.out.println(
                    "PASS : Password mismatch validation working");
        }
    }

    @Test(priority = 5)
    public void verifyInvalidPhoneNumber()
            throws InterruptedException {

        System.out.println(
                "Testing Invalid Phone Number");

        driver.findElement(
                By.id("user_phone"))
                .sendKeys("abcd");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        if (driver.getCurrentUrl()
                .contains("register")) {

            System.out.println(
                    "PASS : Invalid phone validation working");
        }
    }

    @Test(priority = 6)
    public void verifyMandatoryFields()
            throws InterruptedException {

        System.out.println(
                "Testing Mandatory Fields");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        if (driver.getCurrentUrl()
                .contains("register")) {

            System.out.println(
                    "PASS : Mandatory field validation working");
        }
    }

    @Test(priority = 7)
    public void verifyBoundaryTesting()
            throws InterruptedException {

        System.out.println(
                "Testing Boundary Values");

        driver.findElement(
                By.id("user_phone"))
                .sendKeys("123");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(1000);

        if (driver.getCurrentUrl()
                .contains("register")) {

            System.out.println(
                    "PASS : Boundary testing successful");
        }
    }

    @Test(priority = 8)
    public void verifySuccessfulRegistration()
            throws InterruptedException {

        System.out.println(
                "Testing Successful Registration");

        driver.findElement(
                By.id("user_firstname"))
                .sendKeys("Nimisha");

        driver.findElement(
                By.id("user_surname"))
                .sendKeys("Mohan");

        driver.findElement(
                By.id("user_phone"))
                .sendKeys("9876543210");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_email"))
                .sendKeys(
                        "nimisha"
                                + System.currentTimeMillis()
                                + "@gmail.com");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_password"))
                .sendKeys("Nimisha@123");

        driver.findElement(
                By.id(
                        "user_user_detail_attributes_password_confirmation"))
                .sendKeys("Nimisha@123");

        driver.findElement(
                By.name("submit"))
                .click();

        Thread.sleep(2000);

        String currentUrl =
                driver.getCurrentUrl();

        if (currentUrl.contains("login")
                || currentUrl.contains("index")) {

            System.out.println(
                    "PASS : Registration Successful");
        } else {

            System.out.println(
                    "FAIL : Registration Failed");
        }
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}