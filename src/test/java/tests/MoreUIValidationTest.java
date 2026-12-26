package tests;


import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.options.AriaRole;

public class MoreUIValidationTest {
    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;

    @BeforeMethod 
    public void setup(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        context = browser.newContext();
        page =  context.newPage();
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");

    }

    @Test
    public void SwitchingBetweenTwoWindow(){
        Locator NewPageLocator = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Free Access to InterviewQues/ResumeAssistance/Material"));
        Page newPage = context.waitForPage(() -> {NewPageLocator.click();});
        Locator NewPageValidation = newPage.getByText("Documents request");
        assertThat(NewPageValidation).isVisible();
        String WholeLineText = newPage.locator(".red").textContent();
        String NeededUserName = WholeLineText.split(" ")[4];
        System.out.println(NeededUserName);
        page.locator("#username").fill(NeededUserName);
                               //tag[attrebute='value']
        page.locator("input[value='user']").check();
        page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("Okay")).click();
        assertThat(page.locator("input[value='user']")).isChecked();

        page.locator("select[data-style$='btn-info']").selectOption("Teacher");
        assertEquals(page.locator("select[data-style$='btn-info']").inputValue(), "teach");
        
        page.getByText("I Agree to the terms and conditions").check();
        assertThat(page.getByText("I Agree to the terms and conditions")).isChecked();

        page.waitForTimeout(10000);
            

    }
}


