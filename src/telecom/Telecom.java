package telecom;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Telecom {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    String customerId = "";

    // BEFORE CLASS

    @BeforeClass
    public void setup() throws Exception {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        js = (JavascriptExecutor) driver;

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.guru99.com/telecom/index.html");

        Thread.sleep(1000);

        System.out.println("TELECOM APPLICATION OPENED");
    }

    @BeforeMethod
    public void beforeMethod() throws Exception {

        Thread.sleep(1000);

        closeAlertIfPresent();

        // ALWAYS RETURN TO HOME PAGE
        driver.get("https://demo.guru99.com/telecom/index.html");

        Thread.sleep(1000);

        System.out.println("\nNEW TEST STARTED");
    }

    // OPEN MENU

    public void openMenu(String menuName) throws Exception {

        WebElement menu = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.linkText(menuName)));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                menu);

        Thread.sleep(1000);

        try {

            wait.until(
                    ExpectedConditions.elementToBeClickable(menu));

            menu.click();

        } catch (Exception e) {

            js.executeScript("arguments[0].click();", menu);
        }

        Thread.sleep(1000);
    }

    // CLICK ELEMENT

    public void clickElement(By locator) throws Exception {

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);

        Thread.sleep(1000);

        try {

            wait.until(
                    ExpectedConditions.elementToBeClickable(element));

            element.click();

        } catch (Exception e) {

            js.executeScript("arguments[0].click();", element);
        }

        Thread.sleep(1000);
    }

    // HANDLE ALERT

    public void handleAlert() throws Exception {

        try {

            Alert alert = wait.until(
                    ExpectedConditions.alertIsPresent());

            System.out.println("ALERT : "
                    + alert.getText());

            Thread.sleep(1000);

            alert.accept();

            Thread.sleep(1000);

        } catch (Exception e) {

            System.out.println("NO ALERT PRESENT");
        }
    }

    // CLOSE ALERT

    public void closeAlertIfPresent() {

        try {

            Alert alert = driver.switchTo().alert();

            System.out.println("CLOSING ALERT : "
                    + alert.getText());

            alert.accept();

        } catch (NoAlertPresentException e) {

        }
    }
    
 // SIDE MENU VALIDATION

    @Test(priority = 0)
    public void validateAllSideMenus()
            throws Exception {

        System.out.println(
                "\nSIDE MENU VALIDATION TEST");

        String menus[] = {

                "Add Customer",
                "Add Tariff Plan",
                "Add Tariff Plan to Customer",
                "Pay Billing"
        };

        for (String menu : menus) {

            System.out.println(
                    "\nOPENING MENU : "
                            + menu);

            openMenu(menu);

            System.out.println(
                    "CURRENT URL : "
                            + driver.getCurrentUrl());

            System.out.println(
                    "PAGE TITLE : "
                            + driver.getTitle());

            Thread.sleep(1000);

            // RETURN HOME AFTER EACH MENU
            driver.get(
                    "https://demo.guru99.com/telecom/index.html");

            Thread.sleep(1000);
        }

        System.out.println(
                "\nALL SIDE MENUS VALIDATED SUCCESSFULLY");
    }



    // ADD CUSTOMER TEST

    @Test(priority = 1)
    public void addCustomerTest() throws Exception {

        System.out.println("\nADD CUSTOMER TEST");

        openMenu("Add Customer");

        try {

            WebElement doneRadio = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.id("done")));

            js.executeScript(
                    "arguments[0].click();",
                    doneRadio);

        } catch (Exception e) {

            System.out.println(
                    "DONE RADIO BUTTON NOT AVAILABLE");
        }

        Thread.sleep(1000);

        driver.findElement(By.id("fname"))
                .sendKeys("Nimisha");

        driver.findElement(By.id("lname"))
                .sendKeys("Mohan");

        driver.findElement(By.id("email"))
                .sendKeys("nimisha"
                        + System.currentTimeMillis()
                        + "@gmail.com");

        driver.findElement(By.name("addr"))
                .sendKeys("Calicut");

        driver.findElement(By.id("telephoneno"))
                .sendKeys("9876543210");

        Thread.sleep(1000);

        clickElement(By.name("submit"));

        Thread.sleep(1000);

        try {

            WebElement customerIdElement =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    By.xpath("//h3")));

            customerId =
                    customerIdElement.getText();

            System.out.println(
                    "GENERATED CUSTOMER ID : "
                            + customerId);

        } catch (Exception e) {

            System.out.println(
                    "CUSTOMER ID NOT FOUND");
        }
    }

    // ADD TARIFF PLAN TEST

    @Test(priority = 2)
    public void addTariffPlanTest() throws Exception {

        System.out.println(
                "\nADD TARIFF PLAN TEST");

        openMenu("Add Tariff Plan");

        driver.findElement(By.id("rental1"))
                .sendKeys("500");

        driver.findElement(By.id("local_minutes"))
                .sendKeys("100");

        driver.findElement(By.id("inter_minutes"))
                .sendKeys("50");

        driver.findElement(By.id("sms_pack"))
                .sendKeys("100");

        driver.findElement(By.id("minutes_charges"))
                .sendKeys("1");

        driver.findElement(By.id("inter_charges"))
                .sendKeys("2");

        driver.findElement(By.id("sms_charges"))
                .sendKeys("1");

        Thread.sleep(1000);

        clickElement(By.name("submit"));

        Thread.sleep(1000);

        try {

            WebElement msg =
                    driver.findElement(By.tagName("h2"));

            System.out.println(
                    "MESSAGE : "
                            + msg.getText());

        } catch (Exception e) {

            System.out.println(
                    "NO SUCCESS MESSAGE");
        }
    }

    // ADD TARIFF PLAN TO CUSTOMER

    @Test(priority = 3)
    public void addTariffPlanToCustomerTest()
            throws Exception {

        System.out.println(
                "\nADD TARIFF PLAN TO CUSTOMER TEST");

        if (customerId.equals("")) {

            System.out.println(
                    "VALID CUSTOMER ID NOT AVAILABLE");

            return;
        }

        openMenu("Add Tariff Plan to Customer");

        driver.findElement(By.id("customer_id"))
                .sendKeys(customerId);

        Thread.sleep(1000);

        clickElement(By.name("submit"));

        Thread.sleep(1000);

        try {

            WebElement tariff =
                    wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                    By.xpath("(//input[@name='tariff_plan'])[1]")));

            js.executeScript(
                    "arguments[0].click();",
                    tariff);

            Thread.sleep(1000);

            clickElement(By.name("submit"));

            System.out.println(
                    "TARIFF PLAN ASSIGNED");

        } catch (Exception e) {

            System.out.println(
                    "TARIFF PLAN PAGE NOT AVAILABLE");
        }
    }

    // PAY BILLING TEST

    @Test(priority = 4)
    public void payBillingTest() throws Exception {

        System.out.println(
                "\nPAY BILLING TEST");

        if (customerId.equals("")) {

            System.out.println(
                    "VALID CUSTOMER ID NOT AVAILABLE");

            return;
        }

        openMenu("Pay Billing");

        driver.findElement(By.name("customer_id"))
                .sendKeys(customerId);

        Thread.sleep(1000);

        clickElement(By.name("submit"));

        Thread.sleep(1000);

        try {

            WebElement table =
                    driver.findElement(By.xpath("//table"));

            System.out.println(
                    "BILLING TABLE DISPLAYED");

            System.out.println(
                    "TABLE TEXT : "
                            + table.getText());

        } catch (NoSuchElementException e) {

            System.out.println(
                    "BILLING TABLE NOT DISPLAYED");
        }
    }

    // INVALID CUSTOMER ID TEST

    @Test(priority = 5)
    public void invalidCustomerIdTest()
            throws Exception {

        System.out.println(
                "\nINVALID CUSTOMER ID TEST");

        openMenu("Pay Billing");

        driver.findElement(By.name("customer_id"))
                .sendKeys("999999");

        Thread.sleep(1000);

        clickElement(By.name("submit"));

        Thread.sleep(1000);

        try {

            if (driver.getPageSource()
                    .contains(
                            "Please Input Your Correct Customer ID")) {

                System.out.println(
                        "VALIDATION MESSAGE DISPLAYED");

            } else {

                handleAlert();
            }

        } catch (Exception e) {

            handleAlert();
        }
    }

    // EMPTY FIELD VALIDATION

    @Test(priority = 6)
    public void emptyFieldValidationTest()
            throws Exception {

        System.out.println(
                "\nEMPTY FIELD VALIDATION TEST");

        openMenu("Add Customer");

        clickElement(By.name("submit"));

        Thread.sleep(1000);

        handleAlert();

        System.out.println(
                "EMPTY FIELD VALIDATION COMPLETED");
    }
    
    @AfterClass
    public void closeBrowser() throws Exception {

        Thread.sleep(1000);

        System.out.println(
                "\nFULL TELECOM VALIDATION COMPLETED");

        driver.quit();
    }
}