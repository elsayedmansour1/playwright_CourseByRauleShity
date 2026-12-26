package tests;


import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.setDefaultAssertionTimeout;

import javax.naming.Context;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.impl.AssertionsTimeout;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Locator;

public class AdvanceUIValidationTest {
    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeMethod(alwaysRun = true)
    public void setup(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        context = browser.newContext();
        page = context.newPage();
        PlaywrightAssertions.setDefaultAssertionTimeout(10000);
        page.navigate("https://rahulshettyacademy.com/AutomationPractice");
    }

    @Test(groups= "smoke")
    public void checkhiddenAndshowElements(){
        Locator displaytextlocator = page.getByPlaceholder("Hide/Show Example");
        Locator hidboxlocator = page.locator("#hide-textbox");
        Locator showboxlocator = page.locator("#show-textbox");
        hidboxlocator.click();
        assertThat(displaytextlocator).isHidden();
        showboxlocator.click();
        assertThat(displaytextlocator).isVisible();
        
        page.waitForTimeout(10000);

    }

    @Test
    public void checkControlIframe()
    {
        System.out.println("start checkControlIframe test");
        FrameLocator coursesFrameLocator =  page.frameLocator("#courses-iframe");
        assertThat(coursesFrameLocator.getByText("contact@rahulshettyacademy.com")).isVisible();
        Locator coursesLocator = coursesFrameLocator.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Courses"));
        coursesLocator.first().click();
        Locator browseProductsHeading = coursesFrameLocator.getByRole(AriaRole.HEADING,
                new FrameLocator.GetByRoleOptions().setName("Browse products")).first();
        assertThat(browseProductsHeading).isVisible();
        System.out.println(browseProductsHeading.innerText());

    }

}
