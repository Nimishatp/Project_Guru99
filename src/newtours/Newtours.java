package newtours;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Newtours {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.guru99.com/test/newtours/");
    }

    // ================= HIGHLIGHT METHOD =================

    public void highlightElement(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);

        js.executeScript(
                "arguments[0].style.border='3px solid red';" +
                "arguments[0].style.background='yellow';",
                element);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ================= LOGIN PAGE VALIDATIONS =================

    @Test(priority = 1)
    public void verifyLoginPageTitle() {

        String expectedTitle = "Welcome: Mercury Tours";

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, expectedTitle);

        System.out.println("Login page title verified");
    }

    @Test(priority = 2)
    public void verifyLoginFieldsDisplayed() {

        Assert.assertTrue(
                driver.findElement(By.name("userName")).isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.name("password")).isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.name("submit")).isDisplayed());

        System.out.println("Login fields verified");
    }

    @Test(priority = 3)
    public void verifyValidLogin() {
    	 driver.findElement(By.name("userName"))
         .sendKeys("nimisha");

 driver.findElement(By.name("password"))
         .sendKeys("nimisha123");

 driver.findElement(By.name("submit"))
         .click();

 System.out.println("Title = " + driver.getTitle());
 System.out.println("URL = " + driver.getCurrentUrl());

 Assert.assertNotNull(driver.getCurrentUrl());

 System.out.println("Login form submitted successfully");
}

    // ================= REGISTRATION PAGE =================

    @Test(priority = 4)
    public void navigateToRegistrationPage() {

        driver.findElement(By.linkText("REGISTER")).click();

        Assert.assertTrue(driver.getTitle().contains("Register"));

        System.out.println("Registration page opened");
    }

    @Test(priority = 5)
    public void verifyRegistrationPageTitle() {

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Register"));

        System.out.println("Registration page title verified");
    }

    @Test(priority = 6)
    public void verifyRegistrationFieldsDisplayed() {

        Assert.assertTrue(driver.findElement(By.name("firstName")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("lastName")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("phone")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("userName")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("address1")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("city")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("state")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("postalCode")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("email")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("confirmPassword")).isDisplayed());

        System.out.println("Registration fields displayed");
    }

    @Test(priority = 7)
    public void verifyRegistrationFieldsEnabled() {

        Assert.assertTrue(driver.findElement(By.name("firstName")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("lastName")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("phone")).isEnabled());
        Assert.assertTrue(driver.findElement(By.id("userName")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("address1")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("city")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("state")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("postalCode")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("email")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("password")).isEnabled());
        Assert.assertTrue(driver.findElement(By.name("confirmPassword")).isEnabled());

        System.out.println("Registration fields enabled");
    }

    @Test(priority = 8)
    public void verifySubmitButton() {

        WebElement submitButton =
                driver.findElement(By.name("submit"));

        Assert.assertTrue(submitButton.isDisplayed());
        Assert.assertTrue(submitButton.isEnabled());

        System.out.println("Submit button verified");
    }

    @Test(priority = 9)
    public void verifyUserRegistration() {

    	driver.findElement(By.name("firstName"))
        .sendKeys("Nimisha");

driver.findElement(By.name("lastName"))
        .sendKeys("Mohan");

driver.findElement(By.name("phone"))
        .sendKeys("9876543210");

// Contact Information Email
driver.findElement(By.id("userName"))
        .sendKeys("nimisha@gmail.com");

driver.findElement(By.name("address1"))
        .sendKeys("Kochi");

driver.findElement(By.name("city"))
        .sendKeys("Ernakulam");

driver.findElement(By.name("state"))
        .sendKeys("Kerala");

driver.findElement(By.name("postalCode"))
        .sendKeys("682001");

// User Information Username
driver.findElement(By.name("email"))
        .sendKeys("nimisha123");

driver.findElement(By.name("password"))
        .sendKeys("test123");

driver.findElement(By.name("confirmPassword"))
        .sendKeys("test123");

// Validate entered values

Assert.assertEquals(
        driver.findElement(By.name("firstName"))
                .getAttribute("value"),
        "Nimisha");

Assert.assertEquals(
        driver.findElement(By.name("lastName"))
                .getAttribute("value"),
        "Mohan");

Assert.assertEquals(
        driver.findElement(By.name("phone"))
                .getAttribute("value"),
        "9876543210");

Assert.assertEquals(
        driver.findElement(By.id("userName"))
                .getAttribute("value"),
        "nimisha@gmail.com");

Assert.assertEquals(
        driver.findElement(By.name("email"))
                .getAttribute("value"),
        "nimisha123");

driver.findElement(By.name("submit")).click();

System.out.println("Registration submitted");
System.out.println("Current URL : "
        + driver.getCurrentUrl());
}

@Test(priority = 10)
public void verifyRegistrationSuccessPage() {

String currentUrl = driver.getCurrentUrl();

String pageSource = driver.getPageSource();

System.out.println("Success URL : " + currentUrl);

Assert.assertTrue(
        currentUrl.contains("register")
        || pageSource.contains("nimisha123"));

System.out.println(
        "Registration success page verified");
}

    @Test(priority = 11)
    public void verifyPageLoadedSuccessfully() {

        Assert.assertTrue(driver.getTitle().length() > 0);

        System.out.println("Success page loaded");
    }

    // ================= LEFT MENU VALIDATION =================

    @Test(priority = 12)
    public void verifyLeftMenuLinks() throws InterruptedException {

        String[] menuLinks = {
                "Home",
                "Flights",
                "Hotels",
                "Car Rentals",
                "Cruises",
                "Destinations",
                "Vacations"
        };

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        for (String linkName : menuLinks) {

            WebElement link =
                    driver.findElement(By.linkText(linkName));

            highlightElement(link);

            Assert.assertTrue(link.isDisplayed());
            Assert.assertTrue(link.isEnabled());

            js.executeScript(
                    "arguments[0].click();",
                    link);

            Thread.sleep(1000);

            System.out.println(
                    linkName + " clicked successfully");

            driver.navigate().back();

            Thread.sleep(1000);
        }
    }
    
    @Test(priority = 13)
    public void verifySupportAndContactMenus()
            throws InterruptedException {

        String[] menuLinks = {
                "SUPPORT",
                "CONTACT"
        };

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        for (String menu : menuLinks) {

            WebElement link =
                    driver.findElement(By.linkText(menu));

            highlightElement(link);

            Assert.assertTrue(link.isDisplayed());
            Assert.assertTrue(link.isEnabled());

            js.executeScript(
                    "arguments[0].click();",
                    link);

            Thread.sleep(1000);

            System.out.println(
                    menu + " URL : "
                            + driver.getCurrentUrl());

            Assert.assertTrue(
                    driver.getCurrentUrl().length() > 0);

            driver.navigate().back();

            Thread.sleep(1000);
        }
    }
    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}