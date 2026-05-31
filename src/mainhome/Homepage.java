package mainhome;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class Homepage {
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
	public void verifyGuru99BankPage() throws InterruptedException {

		// Verify page title
		String title = driver.getTitle();

		Assert.assertTrue(title.length() > 0);

		// Verify Guru99 Bank heading
		WebElement heading = driver.findElement(
				By.xpath("//h2[contains(text(),'Guru99 Bank')]"));

		Assert.assertTrue(heading.isDisplayed());

		// Verify Email ID textbox
		WebElement emailBox = driver.findElement(
				By.name("emailid"));

		Assert.assertTrue(emailBox.isDisplayed());

		// Enter email
		emailBox.sendKeys("nimisha@gmail.com");

		// Verify Submit button
		WebElement submitBtn = driver.findElement(
				By.name("btnLogin"));

		Assert.assertTrue(submitBtn.isDisplayed());

		// Click Submit
		submitBtn.click();

		Thread.sleep(3000);

		// Verify access details page opened
		String pageSource = driver.getPageSource();

		Assert.assertTrue(pageSource.contains("User ID"));

		System.out.println("Access details generated successfully");

		driver.navigate().back();

		Thread.sleep(2000);
		
	}
	@AfterMethod
	public void tearDown() {

		driver.quit();
	}
}
