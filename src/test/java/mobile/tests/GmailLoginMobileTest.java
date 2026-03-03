package mobile.tests;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import mobile.pages.GmailLoginPageMobile;
import org.testng.Assert;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;

public class GmailLoginMobileTest {

    private AppiumDriver driver;
    private GmailLoginPageMobile gmailLoginPage;

    @BeforeMethod
    @Parameters({"platform", "deviceName", "appiumServerUrl"})
    public void setUp(
            @Optional("android") String platform,
            @Optional("emulator-5554") String deviceName,
            @Optional("http://127.0.0.1:4723") String appiumServerUrl
    ) throws MalformedURLException {

        URL serverUrl = new URL(appiumServerUrl);

        if (platform.equalsIgnoreCase("ios")) {
            XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(deviceName);
            options.withBrowserName("Safari");
            options.setAutomationName("XCUITest");

            driver = new IOSDriver(serverUrl, options);
        } else {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(deviceName);
            options.withBrowserName("Chrome");
            options.setAutomationName("UiAutomator2");

            String chromedriverPath = Paths.get(System.getProperty("user.dir"), "drivers", "chromedriver")
                    .toAbsolutePath().toString();
            options.setChromedriverExecutable(chromedriverPath);

            driver = new AndroidDriver(serverUrl, options);
        }
    }

    @Test
    @Parameters({"email"})
    public void testGmailLoginOnMobile(@Optional("chinmay.moharir@gmail.com") String email) {
        driver.get("https://accounts.google.com/ServiceLogin?service=mail");

        gmailLoginPage = new GmailLoginPageMobile(driver);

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
