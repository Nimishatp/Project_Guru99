package bank;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Bank {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;


    @BeforeClass
    public void setup() throws Exception {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        js = (JavascriptExecutor) driver;

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.guru99.com/V4/");

        Thread.sleep(1000);

        // LOGIN

        driver.findElement(By.name("uid")).sendKeys("mngr661397");

        driver.findElement(By.name("password")).sendKeys("utYrUmE");

        Thread.sleep(1000);

        driver.findElement(By.name("btnLogin")).click();

        Thread.sleep(2000);

        System.out.println("LOGIN SUCCESSFUL");
    }

    // OPEN MENU METHOD
    
    public void openMenu(String menuName) throws Exception {

        // HANDLE ANY PREVIOUS ALERT
        try {

            Alert alert = driver.switchTo().alert();

            System.out.println("CLOSING PREVIOUS ALERT: " + alert.getText());

            alert.accept();

            Thread.sleep(1000);

        } catch (Exception e) {

        }

        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText(menuName)));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                menu);

        Thread.sleep(1000);

        try {

            menu.click();

        } catch (Exception e) {

            js.executeScript("arguments[0].click();", menu);
        }

        Thread.sleep(2000);
    }

    // HANDLE ALERT
   
    public void handleAlert() throws Exception {

        try {

            Alert alert = wait.until(
                    ExpectedConditions.alertIsPresent());

            System.out.println("ALERT: " + alert.getText());

            Thread.sleep(1000);

            alert.accept();

            Thread.sleep(1000);

        } catch (TimeoutException e) {

            System.out.println("NO ALERT DISPLAYED");

        } catch (NoAlertPresentException e) {

            System.out.println("NO ALERT PRESENT");
        }
    }

    // CLEAR FIELD METHOD
    
    public void clearField(String fieldName) {

        driver.findElement(By.name(fieldName)).clear();
    }

    // ADD CUSTOMER EMPTY NAME
   
    @Test(priority = 1)
    public void addCustomerEmptyName() throws Exception {

        System.out.println("\nADD CUSTOMER EMPTY NAME TEST");

        openMenu("New Customer");

        clearField("name");
        clearField("addr");
        clearField("city");
        clearField("state");
        clearField("pinno");
        clearField("telephoneno");
        clearField("emailid");

        driver.findElement(By.name("addr")).sendKeys("Calicut");

        driver.findElement(By.name("city")).sendKeys("Calicut");

        driver.findElement(By.name("state")).sendKeys("Kerala");

        driver.findElement(By.name("pinno")).sendKeys("673001");

        driver.findElement(By.name("telephoneno")).sendKeys("9876543210");

        driver.findElement(By.name("emailid"))
                .sendKeys("emptyname@gmail.com");

        Thread.sleep(1000);

        driver.findElement(By.name("sub")).click();

        Thread.sleep(1000);

        handleAlert();
    }

    // ADD CUSTOMER INVALID PIN
   
    @Test(priority = 2)
    public void addCustomerInvalidPin() throws Exception {

        System.out.println("\nADD CUSTOMER INVALID PIN TEST");

        openMenu("New Customer");

        clearField("name");
        clearField("addr");
        clearField("city");
        clearField("state");
        clearField("pinno");
        clearField("telephoneno");
        clearField("emailid");

        driver.findElement(By.name("name")).sendKeys("Nimisha");

        driver.findElement(By.name("addr")).sendKeys("Calicut");

        driver.findElement(By.name("city")).sendKeys("Calicut");

        driver.findElement(By.name("state")).sendKeys("Kerala");

        driver.findElement(By.name("pinno")).sendKeys("12");

        driver.findElement(By.name("telephoneno")).sendKeys("9876543210");

        driver.findElement(By.name("emailid"))
                .sendKeys("invalidpin@gmail.com");

        Thread.sleep(1000);

        driver.findElement(By.name("sub")).click();

        Thread.sleep(1000);

        handleAlert();
    }

    // ADD CUSTOMER INVALID PHONE
    
    @Test(priority = 3)
    public void addCustomerInvalidPhone() throws Exception {

        System.out.println("\nADD CUSTOMER INVALID PHONE TEST");

        openMenu("New Customer");

        clearField("name");
        clearField("addr");
        clearField("city");
        clearField("state");
        clearField("pinno");
        clearField("telephoneno");
        clearField("emailid");

        driver.findElement(By.name("name")).sendKeys("Anu");

        driver.findElement(By.name("addr")).sendKeys("Kozhikode");

        driver.findElement(By.name("city")).sendKeys("Kozhikode");

        driver.findElement(By.name("state")).sendKeys("Kerala");

        driver.findElement(By.name("pinno")).sendKeys("673001");

        driver.findElement(By.name("telephoneno")).sendKeys("abc123");

        driver.findElement(By.name("emailid"))
                .sendKeys("invalidphone@gmail.com");

        Thread.sleep(1000);

        driver.findElement(By.name("sub")).click();

        Thread.sleep(1000);

        handleAlert();
    }

    // ADD CUSTOMER VALID DATA
    
    @Test(priority = 4)
    public void addCustomerValidData() throws Exception {

        System.out.println("\nADD CUSTOMER VALID DATA TEST");

        openMenu("New Customer");

        clearField("name");
        clearField("addr");
        clearField("city");
        clearField("state");
        clearField("pinno");
        clearField("telephoneno");
        clearField("emailid");

        driver.findElement(By.name("name")).sendKeys("Arya");

        driver.findElement(By.name("rad1")).click();

        WebElement dob = driver.findElement(By.name("dob"));

        dob.clear();

        dob.sendKeys("10");
        dob.sendKeys("10");
        dob.sendKeys("1999");

        driver.findElement(By.name("addr"))
                .sendKeys("Calicut Address");

        driver.findElement(By.name("city"))
                .sendKeys("Calicut");

        driver.findElement(By.name("state"))
                .sendKeys("Kerala");

        driver.findElement(By.name("pinno"))
                .sendKeys("673001");

        driver.findElement(By.name("telephoneno"))
                .sendKeys("9876543210");

        driver.findElement(By.name("emailid"))
                .sendKeys("arya" + System.currentTimeMillis() + "@gmail.com");

        Thread.sleep(1000);

        driver.findElement(By.name("sub")).click();

        Thread.sleep(3000);

        System.out.println("VALID CUSTOMER ADDED");
    }

   
    // EDIT CUSTOMER EMPTY ID

    @Test(priority = 5)
    public void editCustomerEmptyId() throws Exception {

        System.out.println("\nEDIT CUSTOMER EMPTY ID TEST");

        openMenu("Edit Customer");

        clearField("cusid");

        Thread.sleep(1000);

        driver.findElement(By.name("AccSubmit")).click();

        Thread.sleep(1000);

        // NO ALERT EXPECTED HERE
        System.out.println("EMPTY CUSTOMER ID VALIDATION CHECKED");
    }

    // EDIT CUSTOMER INVALID ID

    @Test(priority = 6)
    public void editCustomerInvalidId() throws Exception {

        System.out.println("\nEDIT CUSTOMER INVALID ID TEST");

        openMenu("Edit Customer");

        clearField("cusid");

        driver.findElement(By.name("cusid")).sendKeys("999999");

        Thread.sleep(1000);

        driver.findElement(By.name("AccSubmit")).click();

        Thread.sleep(1000);

        handleAlert();
    }

   
    // DELETE CUSTOMER EMPTY ID
   
    @Test(priority = 7)
    public void deleteCustomerEmptyId() throws Exception {

        System.out.println("\nDELETE CUSTOMER EMPTY ID TEST");

        openMenu("Delete Customer");

        clearField("cusid");

        Thread.sleep(1000);

        driver.findElement(By.name("AccSubmit")).click();

        Thread.sleep(1000);

        // NO ALERT EXPECTED HERE
        System.out.println("EMPTY DELETE CUSTOMER VALIDATION CHECKED");
    }


 // DELETE CUSTOMER INVALID ID

    @Test(priority = 8)
    public void deleteCustomerInvalidId() throws Exception {

        System.out.println("\nDELETE CUSTOMER INVALID ID TEST");

        openMenu("Delete Customer");

        clearField("cusid");

        driver.findElement(By.name("cusid"))
                .sendKeys("999999");

        Thread.sleep(1000);

        driver.findElement(By.name("AccSubmit"))
                .click();

        Thread.sleep(1000);

        // FIRST ALERT
        Alert alert1 = wait.until(
                ExpectedConditions.alertIsPresent());

        System.out.println("FIRST ALERT: "
                + alert1.getText());

        Thread.sleep(1000);

        alert1.accept();

        Thread.sleep(1000);

        // SECOND ALERT
        Alert alert2 = wait.until(
                ExpectedConditions.alertIsPresent());

        System.out.println("SECOND ALERT: "
                + alert2.getText());

        Thread.sleep(1000);

        alert2.accept();

        Thread.sleep(1000);

        System.out.println("INVALID DELETE CUSTOMER TEST COMPLETED");
    }
 // ADD ACCOUNT TEST

    @Test(priority = 9)
    public void addAccountTest() throws Exception {

        System.out.println("\nADD ACCOUNT TEST");

        openMenu("New Account");

        clearField("cusid");
        clearField("inideposit");

        // ENTER CUSTOMER ID
        driver.findElement(By.name("cusid"))
                .sendKeys("12345");

        // SELECT ACCOUNT TYPE
        WebElement accountType =
                driver.findElement(By.name("selaccount"));

        org.openqa.selenium.support.ui.Select select =
                new org.openqa.selenium.support.ui.Select(accountType);

        select.selectByVisibleText("Savings");

        // ENTER INITIAL DEPOSIT
        driver.findElement(By.name("inideposit"))
                .sendKeys("5000");

        Thread.sleep(1000);

        // CLICK SUBMIT
        driver.findElement(By.name("button2")).click();

        Thread.sleep(1000);

        System.out.println("ADD ACCOUNT TEST COMPLETED");
    }
    
 // MINI STATEMENT TEST

    @Test(priority = 10)
    public void miniStatementTest() throws Exception {

        System.out.println("\nMINI STATEMENT TEST");

        openMenu("Mini Statement");

        clearField("accountno");

        // ENTER ACCOUNT NUMBER
        driver.findElement(By.name("accountno"))
                .sendKeys("12345");

        Thread.sleep(1000);

        // CLICK SUBMIT BUTTON
        driver.findElement(By.name("AccSubmit"))
                .click();

        Thread.sleep(1000);

        // HANDLE ALERT IF DISPLAYED
        handleAlert();

        System.out.println("MINI STATEMENT TEST COMPLETED");
    }
    

 // LOGOUT TEST

    @Test(priority = 11)
    public void logoutTest() throws Exception {

        System.out.println("\nLOGOUT TEST");

        // HANDLE ANY PREVIOUS ALERT
        try {

            Alert alert = driver.switchTo().alert();

            System.out.println("CLOSING ALERT: "
                    + alert.getText());

            alert.accept();

            Thread.sleep(1000);

        } catch (Exception e) {

        }

        // FIND LOGOUT LINK
        WebElement logout =
                wait.until(ExpectedConditions
                        .presenceOfElementLocated(
                                By.linkText("Log out")));

        // SCROLL TO LOGOUT
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                logout);

        Thread.sleep(1000);

        // CLICK USING JAVASCRIPT
        js.executeScript(
                "arguments[0].click();",
                logout);

        Thread.sleep(1000);

        // HANDLE LOGOUT ALERT
        try {

            Alert alert = wait.until(
                    ExpectedConditions.alertIsPresent());

            System.out.println("LOGOUT ALERT: "
                    + alert.getText());

            Thread.sleep(1000);

            alert.accept();

            Thread.sleep(2000);

            System.out.println("LOGOUT SUCCESSFUL");

        } catch (Exception e) {

            System.out.println("LOGOUT ALERT NOT DISPLAYED");
        }
    }
    // CLOSE BROWSER

    @AfterClass
    public void closeBrowser() throws Exception {

        Thread.sleep(1000);

        System.out.println("\nFULL BANK VALIDATION COMPLETED");

        driver.quit();
    }
}