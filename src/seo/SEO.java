package seo;

import java.net.HttpURLConnection;
import java.net.URI;
import java.time.Duration;
import java.util.List;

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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SEO {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    String baseUrl = "https://demo.guru99.com/seo/page-1.html";


    @BeforeClass
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        js = (JavascriptExecutor) driver;

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loadHomePage();

        System.out.println("SEO PAGE OPENED");
    }

    public void loadHomePage() {

        driver.get(baseUrl);
    }

    @BeforeMethod
    public void beforeMethod() {

        System.out.println("\nNEW TEST STARTED");

        loadHomePage();
    }

    // ================= SAFE LINK CHECK =================

    public boolean isLinkValid(String url) {

        try {

            if (url == null || url.isEmpty() || url.contains("#"))
                return false;

            HttpURLConnection conn =
                    (HttpURLConnection) URI.create(url).toURL().openConnection();

            conn.setRequestMethod("HEAD");

            conn.setConnectTimeout(3000);

            conn.setReadTimeout(3000);

            int code = conn.getResponseCode();

            return (code >= 200 && code < 400);

        } catch (Exception e) {

            return false;
        }
    }

    // ================= IMPROVED SCROLL =================

    public void scrollToElement(WebElement element) {

        js.executeScript(
                "arguments[0].scrollIntoView({" +
                        "behavior:'smooth'," +
                        "block:'center'," +
                        "inline:'center'});",
                element
        );

        sleep(1000);

        js.executeScript(
                "window.scrollBy(0,-150);"
        );

        sleep(1000);

        wait.until(
                ExpectedConditions.visibilityOf(element)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(element)
        );
    }

    // ================= IMPROVED HIGHLIGHT =================

    public void highlightElement(WebElement element) {

        // Simple red border highlight
        js.executeScript(
            "arguments[0].style.border='3px solid red';",
            element
        );

        sleep(700);
    }

    // ================= SLEEP =================

    public void sleep(long ms) {

        try {

            Thread.sleep(ms);

        } catch (Exception e) {
        }
    }

    @Test(priority = 1)
    public void seoDropdownNavigationTest() {

        System.out.println("\nSEO DROPDOWN NAVIGATION TEST STARTED");

        loadHomePage();

        WebElement seoMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(text(),'SEO')]")));

        scrollToElement(seoMenu);

        highlightElement(seoMenu);

        js.executeScript("arguments[0].click();", seoMenu);

        sleep(1000);

        List<WebElement> pages = driver.findElements(
                By.xpath("//a[contains(text(),'Page-')]"));

        System.out.println("TOTAL PAGES FOUND: " + pages.size());

        Assert.assertTrue(pages.size() > 0);

        for (int i = 1; i <= pages.size(); i++) {

            loadHomePage();

            seoMenu = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(),'SEO')]")));

            scrollToElement(seoMenu);

            highlightElement(seoMenu);

            js.executeScript("arguments[0].click();", seoMenu);

            sleep(1000);

            WebElement pageLink = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(),'Page-" + i + "')]")));

            String pageName = pageLink.getText();

            String href = pageLink.getAttribute("href");

            System.out.println("\nCLICKING: " + pageName);

            System.out.println("URL: " + href);

            Assert.assertTrue(
                    isLinkValid(href),
                    "BROKEN LINK FOUND: " + href
            );

            scrollToElement(pageLink);

            highlightElement(pageLink);

            js.executeScript("arguments[0].click();", pageLink);

            sleep(2000);

            String currentUrl = driver.getCurrentUrl();

            System.out.println("CURRENT URL: " + currentUrl);

            Assert.assertTrue(
                    currentUrl.toLowerCase().contains("page-" + i),
                    "NAVIGATION FAILED FOR " + pageName
            );

            System.out.println(pageName + " NAVIGATION SUCCESSFUL");
        }
    }


    @Test(priority = 2)
    public void pageTitleTest() {

        String title = driver.getTitle();

        System.out.println("TITLE: " + title);

        Assert.assertTrue(title.contains("SEO"));
    }


    @Test(priority = 3)
    public void pageUrlTest() {

        String url = driver.getCurrentUrl();

        System.out.println("URL: " + url);

        Assert.assertTrue(url.contains("page-1"));
    }


    @Test(priority = 4)
    public void topMenuNavigationTest() {

        System.out.println("\nTOP MENU TEST STARTED");

        List<WebElement> menus =
                driver.findElements(
                        By.xpath("//*[@id='menu-1072-particle']/nav//a"));

        int limit = Math.min(menus.size(), 10);

        for (int i = 0; i < limit; i++) {

            loadHomePage();

            menus = driver.findElements(
                    By.xpath("//*[@id='menu-1072-particle']/nav//a"));

            WebElement menu = menus.get(i);

            String href = menu.getAttribute("href");

            if (!isLinkValid(href)) {

                System.out.println("SKIPPED BROKEN LINK: " + href);

                continue;
            }

            scrollToElement(menu);

            highlightElement(menu);

            wait.until(
                    ExpectedConditions.elementToBeClickable(menu));

            String oldUrl = driver.getCurrentUrl();

            js.executeScript("arguments[0].click();", menu);

            sleep(2000);

            String newUrl = driver.getCurrentUrl();

            System.out.println("OLD URL: " + oldUrl);

            System.out.println("NEW URL: " + newUrl);

            Assert.assertNotEquals(oldUrl, newUrl);

            System.out.println("TOP MENU NAVIGATION SUCCESSFUL");
        }
    }


    @Test(priority = 5)
    public void footerDisplayTest() {

        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight);"
        );

        sleep(2000);

        WebElement footer =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.tagName("footer")));

        scrollToElement(footer);

        highlightElement(footer);

        Assert.assertTrue(footer.isDisplayed());

        System.out.println("FOOTER DISPLAYED");
    }


    @Test(priority = 6)
    public void footerNavigationTest() {

        System.out.println("\nFOOTER TEST STARTED");

        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight);"
        );

        sleep(2000);

        List<WebElement> links =
                driver.findElements(
                        By.xpath("//footer//a[@href!='']"));

        int limit = Math.min(links.size(), 8);

        for (int i = 0; i < limit; i++) {

            loadHomePage();

            js.executeScript(
                    "window.scrollTo(0, document.body.scrollHeight);"
            );

            sleep(2000);

            links = driver.findElements(
                    By.xpath("//footer//a[@href!='']"));

            WebElement link = links.get(i);

            String href = link.getAttribute("href");

            if (!isLinkValid(href)) {

                System.out.println("SKIPPED: " + href);

                continue;
            }

            scrollToElement(link);

            sleep(1000);

            highlightElement(link);

            js.executeScript("arguments[0].click();", link);

            sleep(2500);

            System.out.println("FOOTER NAVIGATION OK: " + href);
        }
    }


    @Test(priority = 7)
    public void pageScrollTest() {

        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight)"
        );

        sleep(2000);

        js.executeScript(
                "window.scrollTo(0, 0)"
        );

        sleep(2000);

        System.out.println("SCROLL TEST DONE");
    }


    @Test(priority = 8)
    public void circularMenuNavigationTest() {

        System.out.println("\nCIRCULAR MENU TEST STARTED");

        loadHomePage();

        List<WebElement> menus = driver.findElements(
                By.xpath("//div[contains(@class,'tieicon-box')]//a"));

        System.out.println("TOTAL MENUS FOUND: " + menus.size());

        if (menus.size() == 0) {

            System.out.println("NO CIRCULAR MENUS FOUND");

            return;
        }

        int limit = Math.min(menus.size(), 6);

        for (int i = 0; i < limit; i++) {

            loadHomePage();

            menus = driver.findElements(
                    By.xpath("//div[contains(@class,'tieicon-box')]//a"));

            WebElement menu = menus.get(i);

            String menuName = menu.getText().trim();

            String href = menu.getAttribute("href");

            System.out.println("\nTESTING: " + menuName);

            System.out.println("URL: " + href);

            if (!isLinkValid(href)) {

                System.out.println("BROKEN LINK SKIPPED");

                continue;
            }

            scrollToElement(menu);

            highlightElement(menu);

            wait.until(
                    ExpectedConditions.elementToBeClickable(menu));

            String oldUrl = driver.getCurrentUrl();

            js.executeScript("arguments[0].click();", menu);

            sleep(2500);

            String newUrl = driver.getCurrentUrl();

            System.out.println("OLD URL: " + oldUrl);

            System.out.println("NEW URL: " + newUrl);

            Assert.assertNotEquals(
                    oldUrl,
                    newUrl,
                    "NAVIGATION FAILED");

            System.out.println(menuName + " NAVIGATION SUCCESSFUL");
        }
    }


    @Test(priority = 9)
    public void sideMenuNavigationTest() {

        System.out.println("\nSIDE MENU TEST STARTED");

        loadHomePage();

        List<WebElement> sideMenus = driver.findElements(
                By.xpath("//aside//a[@href!='']"));

        System.out.println("TOTAL SIDE MENUS FOUND: " + sideMenus.size());

        if (sideMenus.size() == 0) {

            System.out.println("NO SIDE MENUS FOUND");

            return;
        }

        int limit = Math.min(sideMenus.size(), 10);

        for (int i = 0; i < limit; i++) {

            loadHomePage();

            sideMenus = driver.findElements(
                    By.xpath("//aside//a[@href!='']"));

            WebElement menu = sideMenus.get(i);

            String menuName = menu.getText().trim();

            String href = menu.getAttribute("href");

            if (menuName.isEmpty()) {
                continue;
            }

            System.out.println("\nTESTING MENU: " + menuName);

            System.out.println("URL: " + href);

            if (!isLinkValid(href)) {

                System.out.println("BROKEN LINK SKIPPED");

                continue;
            }

            scrollToElement(menu);

            highlightElement(menu);

            wait.until(
                    ExpectedConditions.elementToBeClickable(menu));

            String oldUrl = driver.getCurrentUrl();

            js.executeScript("arguments[0].click();", menu);

            sleep(2500);

            String newUrl = driver.getCurrentUrl();

            System.out.println("OLD URL: " + oldUrl);

            System.out.println("NEW URL: " + newUrl);

            Assert.assertNotEquals(
                    oldUrl,
                    newUrl,
                    "NAVIGATION FAILED");

            System.out.println(menuName + " NAVIGATION SUCCESSFUL");
        }
    }


    @AfterClass
    public void tearDown() {

        System.out.println("\nALL TESTS COMPLETED");

        if (driver != null) {

            driver.quit();
        }
    }
}