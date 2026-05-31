package agile;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.Select;

//import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class Agile {

	WebDriver driver;

	@BeforeClass
	public void setup() throws InterruptedException {

		// DISABLE PASSWORD POPUP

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
		.implicitlyWait(Duration.ofSeconds(10));

		driver.get(
		"https://demo.guru99.com/Agile_Project/Agi_V1/");

		System.out.println(
		"Agile Project Page Opened");

		Thread.sleep(1000);

		// LOGIN

		driver.findElement(By.name("uid"))
				.sendKeys("1303");

		driver.findElement(By.name("password"))
				.sendKeys("Guru99");

		driver.findElement(By.name("btnLogin"))
				.click();

		Thread.sleep(1000);

		try {

			Alert alert =
			driver.switchTo().alert();

			System.out.println(
			"Login Alert : "
			+ alert.getText());

			alert.accept();

		}

		catch (Exception e) {

			System.out.println(
			"No Login Alert");
		}

		System.out.println(
		"LOGIN SUCCESSFUL");
	}

	// FIRST MINI STATEMENT TEST

	@Test(priority = 1)
	public void verifyFirstMiniStatement()
			throws InterruptedException {

		JavascriptExecutor js =
		(JavascriptExecutor) driver;

		// REMOVE POPUPS

		js.executeScript(
		"document.querySelectorAll('iframe, .popup, .fc-dialog-container').forEach(e => e.remove());");

		// MINI STATEMENT MENU

		WebElement miniStatementMenu =
		driver.findElement(
		By.linkText("Mini Statement"));

		js.executeScript(
		"arguments[0].style.background='yellow';" +
		"arguments[0].style.border='3px solid red';",
		miniStatementMenu);

		Thread.sleep(1000);

		js.executeScript(
		"arguments[0].style.background='';" +
		"arguments[0].style.border='';",
		miniStatementMenu);

		// CLICK USING JS

		js.executeScript(
		"arguments[0].click();",
		miniStatementMenu);

		System.out.println(
		"Mini Statement Menu Clicked");

		Thread.sleep(2000);

		// FIRST ACCOUNT NUMBER

		WebElement accountNo =
		driver.findElement(By.name("accountno"));

		js.executeScript(
		"arguments[0].style.background='yellow';" +
		"arguments[0].style.border='3px solid red';",
		accountNo);

		Select select =
		new Select(accountNo);

		select.selectByIndex(1);

		System.out.println(
		"First Account Selected");

		Thread.sleep(1000);

		js.executeScript(
		"arguments[0].style.background='';" +
		"arguments[0].style.border='';",
		accountNo);

		// SUBMIT BUTTON

		WebElement submitBtn =
		driver.findElement(By.name("AccSubmit"));

		js.executeScript(
		"arguments[0].scrollIntoView({block:'center'});",
		submitBtn);

		Thread.sleep(1000);

		// REMOVE POPUPS AGAIN

		js.executeScript(
		"document.querySelectorAll('iframe, .popup, .fc-dialog-container').forEach(e => e.remove());");

		// CLICK USING JS

		js.executeScript(
		"arguments[0].click();",
		submitBtn);

		System.out.println(
		"First Mini Statement Submitted");

		Thread.sleep(1000);

		// HANDLE ALERT

		try {

			Alert alert =
			driver.switchTo().alert();

			System.out.println(
			"Alert : "
			+ alert.getText());

			alert.accept();
		}

		catch (Exception e) {

			System.out.println(
			"No Alert Present");
		}
	}

	// SECOND MINI STATEMENT TEST

	@Test(priority = 2)
	public void verifySecondMiniStatement()
			throws InterruptedException {

		JavascriptExecutor js =
		(JavascriptExecutor) driver;

		driver.navigate().back();

		Thread.sleep(1000);

		// REMOVE POPUPS

		js.executeScript(
		"document.querySelectorAll('iframe, .popup, .fc-dialog-container').forEach(e => e.remove());");

		// MINI STATEMENT MENU

		WebElement miniStatementMenu =
		driver.findElement(
		By.linkText("Mini Statement"));

		js.executeScript(
		"arguments[0].scrollIntoView({block:'center'});",
		miniStatementMenu);

		Thread.sleep(1000);

		// CLICK USING JS

		js.executeScript(
		"arguments[0].click();",
		miniStatementMenu);

		System.out.println(
		"Second Mini Statement Menu Clicked");

		Thread.sleep(1000);

		// SECOND ACCOUNT NUMBER

		WebElement accountNo =
		driver.findElement(By.name("accountno"));

		js.executeScript(
		"arguments[0].style.background='yellow';" +
		"arguments[0].style.border='3px solid red';",
		accountNo);

		Select select =
		new Select(accountNo);

		select.selectByIndex(2);

		System.out.println(
		"Second Account Selected");

		Thread.sleep(1000);

		js.executeScript(
		"arguments[0].style.background='';" +
		"arguments[0].style.border='';",
		accountNo);

		// SUBMIT BUTTON

		WebElement submitBtn =
		driver.findElement(By.name("AccSubmit"));

		js.executeScript(
		"arguments[0].scrollIntoView({block:'center'});",
		submitBtn);

		Thread.sleep(1000);

		// REMOVE POPUPS AGAIN

		js.executeScript(
		"document.querySelectorAll('iframe, .popup, .fc-dialog-container').forEach(e => e.remove());");

		// CLICK USING JS

		js.executeScript(
		"arguments[0].click();",
		submitBtn);

		System.out.println(
		"Second Mini Statement Submitted");

		Thread.sleep(1000);

		// HANDLE ALERT

		try {

			Alert alert =
			driver.switchTo().alert();

			System.out.println(
			"Alert : "
			+ alert.getText());

			alert.accept();
		}

		catch (Exception e) {

			System.out.println(
			"No Alert Present");
		}
	}

	// LOGOUT TEST

	@Test(priority = 3)
	public void logoutTest()
			throws InterruptedException {

		JavascriptExecutor js =
		(JavascriptExecutor) driver;

		driver.navigate().back();

		Thread.sleep(1000);

		// REMOVE POPUPS

		js.executeScript(
		"document.querySelectorAll('iframe, .popup, .fc-dialog-container').forEach(e => e.remove());");

		WebElement logoutBtn =
		driver.findElement(
		By.xpath("//a[contains(text(),'Log out')]"));

		js.executeScript(
		"arguments[0].scrollIntoView({block:'center'});",
		logoutBtn);

		Thread.sleep(1000);

		// CLICK USING JS

		js.executeScript(
		"arguments[0].click();",
		logoutBtn);

		System.out.println(
		"Logout Button Clicked");

		Thread.sleep(1000);

		try {

			Alert logoutAlert =
			driver.switchTo().alert();

			System.out.println(
			"Logout Alert : "
			+ logoutAlert.getText());

			logoutAlert.accept();

			System.out.println(
			"Logout Successful");
		}

		catch (Exception e) {

			System.out.println(
			"No Logout Alert Present");
		}
	}

	@AfterClass
	public void tearDown() {

		driver.quit();
	}
}