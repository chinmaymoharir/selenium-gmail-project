package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.GmailLoginPage;

public class GmailLoginTest {

    private WebDriver driver;
    private GmailLoginPage gmailLoginPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @Test
    @Parameters({"email"})
    public void testGmailLogin(@org.testng.annotations.Optional("chinmay.moharir@gmail.com") String email) {
        driver.get("https://accounts.google.com/ServiceLogin?service=mail");

        gmailLoginPage = new GmailLoginPage(driver);

        gmailLoginPage.clickSignInIfPresent();

        gmailLoginPage.enterEmail(email);

        gmailLoginPage.clickNext();

        String title = gmailLoginPage.getPageTitle();
        Assert.assertNotNull(title, "Page title should not be null after clicking Next");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
