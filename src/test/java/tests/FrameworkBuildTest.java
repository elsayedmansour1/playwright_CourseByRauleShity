package tests;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Locator.FilterOptions;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

import pages.AdminEventsPage;
import pages.BookingFormPage;
import pages.DashboardPage;
import pages.EventPage;
import pages.LogingPage;
import utils.DataProviderUtil;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
// import static org.testng.Assert.assertEquals;

public class FrameworkBuildTest extends TestBase {
    
    @DataProvider(name = "eventBookingData")
    public Object[][] eventBookingData() throws IOException {
        return DataProviderUtil.jsonData("/src/test/resources/testData_TC1.json");
    }

    @Test(dataProvider= "eventBookingData",groups = "smoke")
    public void loadingLoginPage(HashMap<String,String> data) {
        LogingPage loginPage = new LogingPage(page, url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitforEventToLoad();

        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createNewEvent(
            data.get("eventTitle"),
            data.get("description"),
            data.get("category"),
            data.get("city"),
            data.get("venue"),
            data.get("dateTime"),
            data.get("price"),
            data.get("seats")
        );
        EventPage eventPage = new EventPage(page);
        eventPage.goTo();
        Locator yourEventCard = eventPage.findEventCard(data.get("eventTitle"));
        int availableSeatsBeforeBooking = eventPage.getSeatsCount(yourEventCard);
        BookingFormPage bookingFormPage = eventPage.proceedToBooking(yourEventCard);

        bookingFormPage.enterBookingInfo(
            data.get("name"),
            data.get("email"),
            data.get("phoneNumber")
        );

        

        //assert on the new booking got added to my booking page
        String bookingRef = page.locator(".booking-ref").innerText();
        System.out.println(bookingRef);
            //click on view my Booking
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();   
            //gather all booking references for all booking tickets 
        Locator AllBookingRef = page.locator(".booking-ref");
        Locator lastBookingRefLocator = AllBookingRef.filter(new FilterOptions().setHasText(bookingRef));
        assertThat(lastBookingRefLocator).isVisible();

        //assert on the remaining available seats decreate by the number of reserved tickets
        page.locator("#nav-events").click();
        page.waitForTimeout(1000);

        eventPage.goTo();
        yourEventCard = eventPage.findEventCard(data.get("eventTitle"));
        int availableSeatsAfterBooking = eventPage.getSeatsCount(yourEventCard);

        assertEquals(availableSeatsBeforeBooking, availableSeatsAfterBooking+2);


    }

    // @Test
    // void enterSignIn(){

    // }
}
