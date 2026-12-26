package tests;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class TestBase {
    Playwright playwright;
    Browser browser;
    Page page;
    String url;
    @BeforeMethod(alwaysRun = true)
    public void setup() throws IOException {
        System.out.println("Starting of the tests");
        Properties prop = new Properties();
        try (InputStream file = TestBase.class.getResourceAsStream("/config.properties")) {
            if (file == null) {
                throw new FileNotFoundException("config.properties is missing from the test classpath");
            }
            prop.load(file);
        }
        String BrowserName = (System.getProperty("browser")!= null) ? System.getProperty("browser") : prop.getProperty("browser");
        playwright = Playwright.create();
        System.out.println(BrowserName);
        if("saferi".equals(BrowserName)){
            browser = playwright.webkit().launch();
        } else if("firefox".equals(BrowserName)){
            browser = playwright.firefox().launch();
        } else {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        }
        page = browser.newPage();
        page.setDefaultTimeout(15000);
        PlaywrightAssertions.setDefaultAssertionTimeout(10000);
        url = prop.getProperty("loginpageURL");

    }
}
