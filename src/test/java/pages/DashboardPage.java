package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DashboardPage {
    Page page;
    private static final String myBookingsLocator = "#nav-bookings";

    public DashboardPage(Page page){
        this.page = page;
    }

    public void waitforEventToLoad(){
        Locator locator = page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Browse Events →"));
        assertThat(locator).isVisible();
    }

    public MyBookingsPage goToMyBookings(){
        page.locator(myBookingsLocator).click();

        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        return myBookingsPage;
    }
}
