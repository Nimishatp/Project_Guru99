package selenium;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class Seleniummenu {
	WebDriver driver;

	@BeforeMethod
	public void setup() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demo.guru99.com/");
	}

	@Test
	public void verifyAllDropdownMenus()
			throws InterruptedException {

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		// Total dropdown menus
		List<WebElement> menus = driver.findElements(
				By.xpath("//ul[@class='dropdown-menu']//li/a"));

		int totalMenus = menus.size();

		System.out.println("Total Menus : "
				+ totalMenus);

		// Start from first menu
		for (int i = 0; i < totalMenus; i++) {

			// Open Selenium menu again
			WebElement seleniumMenu = driver.findElement(
					By.xpath("//a[contains(text(),'Selenium')]"));

			seleniumMenu.click();

			Thread.sleep(1500);

			// Force dropdown visible
			js.executeScript(
			"document.querySelector('.dropdown-menu').style.display='block';");

			Thread.sleep(1500);

			// Re-fetch dropdowns
			menus = driver.findElements(
					By.xpath("//ul[@class='dropdown-menu']//li/a"));

			WebElement menu = menus.get(i);

			String menuName = menu.getText().trim();

			// Skip empty menu
			if (menuName.isEmpty()) {

				continue;
			}

			System.out.println(
					"Selecting : "
							+ menuName);

			// Highlight menu
			js.executeScript(
			"arguments[0].style.background='yellow';",
			menu);

			Thread.sleep(1500);

			// Remove highlight after viewing
			js.executeScript(
			"arguments[0].style.background='';",
			menu);

			// Click menu
			js.executeScript(
			"arguments[0].click();",
			menu);

			Thread.sleep(1000);

			System.out.println(
					"Opened : "
							+ driver.getCurrentUrl());

			// PAGE TESTING

			// Flash Movie Demo
			if (menuName.equals(
					"Flash Movie Demo")) {

				WebElement flash =
						driver.findElement(
						By.xpath("//embed"));

				Assert.assertTrue(
						flash.isDisplayed());

				System.out.println(
						"Flash Movie Demo Tested");
			}

			// Radio & Checkbox Demo
			else if (menuName.equals(
					"Radio & Checkbox Demo")) {

				WebElement radio =
						driver.findElement(
						By.id("vfb-7-1"));

				radio.click();

				Assert.assertTrue(
						radio.isSelected());

				System.out.println(
						"Radio Button Tested");

				WebElement checkbox =
						driver.findElement(
						By.id("vfb-6-0"));

				checkbox.click();

				Assert.assertTrue(
						checkbox.isSelected());

				System.out.println(
						"Checkbox Tested");
			}

			// Table Demo
			else if (menuName.equals(
					"Table Demo")) {

				WebElement table =
						driver.findElement(
						By.tagName("table"));

				Assert.assertTrue(
						table.isDisplayed());

				System.out.println(
						"Table Demo Tested");
			}

			// Accessing Link
			else if (menuName.equals(
					"Accessing Link")) {

				WebElement link =
						driver.findElement(
						By.linkText("click here"));

				Assert.assertTrue(
						link.isDisplayed());

				System.out.println(
						"Accessing Link Tested");
			}

			// Ajax Demo
			else if (menuName.equals(
					"Ajax Demo")) {

				WebElement yesRadio =
						driver.findElement(
						By.id("yes"));

				yesRadio.click();

				driver.findElement(
						By.id("buttoncheck"))
						.click();

				Thread.sleep(2000);

				System.out.println(
						"Ajax Demo Tested");
			}

			
			// Delete Customer Form
			else if (menuName.equals(
					"Delete Customer Form")) {

				driver.findElement(
						By.name("cusid"))
						.sendKeys("12345");

				driver.findElement(
						By.name("submit"))
						.click();

				Thread.sleep(1000);

				// First Alert
				Alert alert1 =
						driver.switchTo().alert();

				System.out.println(
						"Alert 1 : "
								+ alert1.getText());

				alert1.accept();

				Thread.sleep(1000);

				// Second Alert
				Alert alert2 =
						driver.switchTo().alert();

				System.out.println(
						"Alert 2 : "
								+ alert2.getText());

				alert2.accept();

				Thread.sleep(2000);

				System.out.println(
						"Delete Customer Tested");
			}
			// Login
			else if (menuName.equals(
					"Login")) {

				driver.findElement(
						By.id("email"))
						.sendKeys(
						"admin@gmail.com");

				driver.findElement(
						By.id("passwd"))
						.sendKeys("12345");

				driver.findElement(
						By.id("SubmitLogin"))
						.click();

				Thread.sleep(1000);

				System.out.println(
						"Login Page Tested");
				// Return to main homepage
				driver.navigate().to("https://demo.guru99.com/");

				Thread.sleep(3000);
			}

			Thread.sleep(2000);

			
			// Go back only for normal pages
			if (!menuName.equals("Login")) {

				driver.navigate().back();

				Thread.sleep(3000);
			}
		}
	}

	@AfterMethod
	public void tearDown() {

		driver.quit();
	}
	}