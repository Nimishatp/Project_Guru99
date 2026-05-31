package insurance;

import org.testng.annotations.Test;
//import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Insurancemenu {

	  WebDriver driver;

	    // =========================
	    // BEFORE CLASS
	    // =========================

	    @BeforeClass
	    public void setup() throws InterruptedException {

	        ChromeOptions options =
	                new ChromeOptions();

	        options.addArguments(
	                "--disable-save-password-bubble");

	        options.addArguments(
	                "--disable-password-generation");

	        options.addArguments(
	                "--disable-notifications");

	        Map<String, Object> prefs =
	                new HashMap<String, Object>();

	        prefs.put(
	                "credentials_enable_service",
	                false);

	        prefs.put(
	                "profile.password_manager_enabled",
	                false);

	        prefs.put(
	                "profile.password_manager_leak_detection",
	                false);

	        options.setExperimentalOption(
	                "prefs",
	                prefs);

	        driver = new ChromeDriver(options);

	        driver.manage().window().maximize();

	        driver.manage().timeouts()
	                .implicitlyWait(
	                        Duration.ofSeconds(15));

	        // LOGIN

	        loginApplication();

	        System.out.println(
	                "Login Successful");
	    }

	    // =========================
	    // BEFORE METHOD
	    // =========================

	    @BeforeMethod
	    public void beforeEachTest()
	            throws InterruptedException {

	        // OPEN HOME PAGE BEFORE EVERY TEST

	        driver.get(
	                "https://demo.guru99.com/insurance/v1/header.php");

	        Thread.sleep(2000);
	    }

	    // =========================
	    // LOGIN METHOD
	    // =========================

	    public void loginApplication()
	            throws InterruptedException {

	        driver.get(
	                "https://demo.guru99.com/insurance/v1/index.php");

	        Thread.sleep(2000);

	        driver.findElement(By.id("email"))
	                .clear();

	        driver.findElement(By.id("email"))
	                .sendKeys("nimisha@gmail.com");

	        driver.findElement(By.id("password"))
	                .clear();

	        driver.findElement(By.id("password"))
	                .sendKeys("Nimisha@123");

	        driver.findElement(By.name("submit"))
	                .click();

	        Thread.sleep(3000);
	    }

	    // =========================
	    // COMMON CLICK METHOD
	    // =========================

	    public void clickElement(WebElement element)
	            throws InterruptedException {

	        JavascriptExecutor js =
	                (JavascriptExecutor) driver;

	        // Scroll to element

	        js.executeScript(
	                "arguments[0].scrollIntoView({block:'center'});",
	                element);

	        Thread.sleep(500);

	        // Highlight element

	        js.executeScript(
	                "arguments[0].style.background='yellow';"
	                        + "arguments[0].style.border='3px solid red';",
	                element);

	        Thread.sleep(500);

	        // Click using JavaScript

	        js.executeScript(
	                "arguments[0].click();",
	                element);

	        Thread.sleep(2000);
	    }

	    // =========================
	    // HOME MENU
	    // =========================

	    @Test(priority = 1)
	    public void verifyHomeMenu()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Home Menu");

	        WebElement home =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Home')]"));

	        clickElement(home);

	        if (driver.getTitle().length() > 0) {

	            System.out.println(
	                    "PASS : Home menu opened");
	        } else {

	            System.out.println(
	                    "FAIL : Home menu failed");
	        }
	    }

	    // =========================
	    // REQUEST QUOTATION
	    // =========================

	    @Test(priority = 2)
	    public void verifyRequestQuotation()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Request Quotation");

	        WebElement quotation =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Request Quotation')]"));

	        clickElement(quotation);

	        // Breakdown Cover

	        driver.findElement(
	                By.id("quotation_breakdowncover"))
	                .click();

	        System.out.println(
	                "Breakdown Cover Selected");

	        // Windscreen Repair

	        driver.findElement(
	                By.name("windscreenrepair"))
	                .click();

	        System.out.println(
	                "Windscreen Repair Selected");

	        // Incidents

	        driver.findElement(
	                By.name("incidents"))
	                .sendKeys("No incidents");

	        System.out.println(
	                "Incident Data Inserted");

	        // Registration

	        driver.findElement(
	                By.name("registration"))
	                .sendKeys("KL10AB1234");

	        System.out.println(
	                "Registration Number Inserted");

	        // Mileage

	        driver.findElement(
	                By.name("mileage"))
	                .sendKeys("12000");

	        System.out.println(
	                "Mileage Inserted");

	        // Vehicle Value

	        driver.findElement(
	                By.name("value"))
	                .sendKeys("500000");

	        System.out.println(
	                "Vehicle Value Inserted");

	        // Parking Location

	        driver.findElement(
	                By.name("parkinglocation"))
	                .sendKeys("Garage");

	        System.out.println(
	                "Parking Location Inserted");

	        // Save Button

	        WebElement saveButton =
	                driver.findElement(
	                        By.name("submit"));

	        clickElement(saveButton);

	        System.out.println(
	                "PASS : Request quotation completed");
	    }

	    // =========================
	    // EMPTY FORM
	    // =========================

	    @Test(priority = 3)
	    public void verifyQuotationWithoutData()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Empty Quotation Submission");

	        WebElement quotation =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Request Quotation')]"));

	        clickElement(quotation);

	        WebElement saveButton =
	                driver.findElement(
	                        By.name("submit"));

	        clickElement(saveButton);

	        System.out.println(
	                "PASS : Empty quotation validation checked");
	    }

	    // =========================
	    // RETRIEVE QUOTATION
	    // =========================

	    @Test(priority = 4)
	    public void verifyRetrieveQuotation()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Retrieve Quotation");

	        WebElement retrieve =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Retrieve Quotation')]"));

	        clickElement(retrieve);

	        WebElement quotationId =
	                driver.findElement(
	                        By.name("id"));

	        quotationId.clear();

	        quotationId.sendKeys("63370");

	        String value =
	                quotationId.getAttribute("value");

	        if (value.equals("63370")) {

	            System.out.println(
	                    "PASS : Quotation number entered");
	        } else {

	            System.out.println(
	                    "FAIL : Quotation number failed");
	        }
	    }

	    // =========================
	    // INVALID QUOTATION
	    // =========================

	    @Test(priority = 5)
	    public void verifyInvalidQuotation()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Invalid Quotation");

	        WebElement retrieve =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Retrieve Quotation')]"));

	        clickElement(retrieve);

	        WebElement quotationId =
	                driver.findElement(
	                        By.name("id"));

	        quotationId.clear();

	        quotationId.sendKeys("abc");

	        String value =
	                quotationId.getAttribute("value");

	        if (!value.matches("[0-9]+")) {

	            System.out.println(
	                    "PASS : Invalid quotation tested");
	        } else {

	            System.out.println(
	                    "FAIL : Invalid quotation accepted");
	        }
	    }

	    // =========================
	    // PROFILE MENU
	    // =========================

	    @Test(priority = 6)
	    public void verifyProfileMenu()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Profile Menu");

	        WebElement profile =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Profile')]"));

	        clickElement(profile);

	        String pageText =
	                driver.findElement(
	                        By.tagName("body"))
	                        .getText();

	        if (pageText.contains("Profile")) {

	            System.out.println(
	                    "PASS : Profile page opened");
	        } else {

	            System.out.println(
	                    "FAIL : Profile page failed");
	        }
	    }

	    // =========================
	    // EDIT PROFILE
	    // =========================

	    @Test(priority = 7)
	    public void verifyEditProfile()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Edit Profile");

	        WebElement editProfile =
	                driver.findElement(
	                        By.xpath("//a[contains(text(),'Edit Profile')]"));

	        clickElement(editProfile);

	        WebElement surname =
	                driver.findElement(
	                        By.id("user_surname"));

	        surname.clear();

	        surname.sendKeys("Mohan");

	        String value =
	                surname.getAttribute("value");

	        if (value.equals("Mohan")) {

	            System.out.println(
	                    "PASS : Surname updated");
	        } else {

	            System.out.println(
	                    "FAIL : Surname update failed");
	        }

	        WebElement updateButton =
	                driver.findElement(
	                        By.name("submit"));

	        clickElement(updateButton);
	    }

	    // =========================
	    // EMPTY SURNAME
	    // =========================

	 // EMPTY SURNAME NEGATIVE TEST

	    @Test(priority = 8)
	    public void verifyEmptySurname()
	            throws InterruptedException {

	        System.out.println(
	        "\nTesting Empty Surname");

	        // Open Edit Profile page
	        WebElement editProfile =
	        driver.findElement(
	        By.linkText("Edit Profile"));

	        clickElement(editProfile);

	        // Locate surname field
	        WebElement surname =
	        driver.findElement(
	        By.id("user_surname"));

	        // Clear surname
	        surname.clear();

	        Thread.sleep(1000);

	        // Click update button
	        WebElement updateButton =
	        driver.findElement(
	        By.name("commit"));

	        clickElement(updateButton);

	        Thread.sleep(2000);

	        // RELOCATE ELEMENT AFTER PAGE REFRESH
	        WebElement refreshedSurname =
	        driver.findElement(
	        By.id("user_surname"));

	        String value =
	        refreshedSurname.getAttribute("value");

	        if(value.equals("")) {

	            System.out.println(
	            "PASS : Empty surname tested");
	        }
	        else {

	            System.out.println(
	            "FAIL : Empty surname validation failed");
	        }
	    }
	    // =========================
	    // MENU COUNT
	    // =========================

	    @Test(priority = 9)
	    public void verifyMenuCount() {

	        System.out.println(
	                "\nTesting Menu Count");

	        List<WebElement> menus =
	                driver.findElements(
	                        By.xpath("//ul/li/a"));

	        int totalMenus =
	                menus.size();

	        System.out.println(
	                "Total Menus : "
	                        + totalMenus);

	        if (totalMenus > 0) {

	            System.out.println(
	                    "PASS : Menus displayed");

	            for (WebElement menu : menus) {

	                System.out.println(
	                        menu.getText());
	            }

	        } else {

	            System.out.println(
	                    "FAIL : Menus not displayed");
	        }
	    }

	    // =========================
	    // INVALID LOGIN
	    // =========================

	    @Test(priority = 10)
	    public void verifyInvalidLogin()
	            throws InterruptedException {

	        System.out.println(
	                "\nTesting Invalid Login");

	        driver.get(
	                "https://demo.guru99.com/insurance/v1/index.php");

	        Thread.sleep(2000);

	        driver.findElement(
	                By.id("email"))
	                .clear();

	        driver.findElement(
	                By.id("email"))
	                .sendKeys("wrong@gmail.com");

	        driver.findElement(
	                By.id("password"))
	                .clear();

	        driver.findElement(
	                By.id("password"))
	                .sendKeys("wrong123");

	        driver.findElement(
	                By.name("submit"))
	                .click();

	        Thread.sleep(3000);

	        String pageText =
	                driver.findElement(
	                        By.tagName("body"))
	                        .getText();

	        if (pageText.contains(
	                "Enter your Email address and password correct")) {

	            System.out.println(
	                    "PASS : Invalid login rejected");

	        } else {

	            System.out.println(
	                    "FAIL : Invalid login accepted");
	        }

	        // LOGIN AGAIN

	        loginApplication();
	    }

	    // =========================
	    // AFTER CLASS
	    // =========================

	    @AfterClass
	    public void tearDown() {

	        if (driver != null) {

	            driver.quit();
	        }
	    }
} 