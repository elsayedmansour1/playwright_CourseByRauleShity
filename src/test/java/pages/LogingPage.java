package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LogingPage {

    String url;
    Page page;
    private static final String Email_label= "elsayedmansour1221@gmail.com";
    private static final String Password_label = "XygX300#";

    public LogingPage(Page page, String url)
    {
        this.url = url;
        this.page = page;
    }

    public DashboardPage loginToApplication(){
        return loginToApplication(Email_label, Password_label);
    }

    public DashboardPage loginToApplication(String email, String password){

        page.navigate(url);
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        //fullfill the needed paramater to login
        page.getByLabel("Email").fill(email);
        page.getByLabel("Password").fill(password,new Locator.FillOptions().setTimeout(1000));
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign in")).click();
        DashboardPage dashboardPage = new DashboardPage(page);
        return dashboardPage;
    }
}
