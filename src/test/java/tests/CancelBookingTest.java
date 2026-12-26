package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.io.IOException;
import java.util.HashMap;
import java.util.regex.Pattern;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.BookingDetailsPage;
import pages.DashboardPage;
import pages.LogingPage;
import pages.MyBookingsPage;
import utils.DataProviderUtil;

public class CancelBookingTest extends TestBase {

    private static final String homeURL = "https://eventhub.rahulshettyacademy.com/";

    @DataProvider(name = "cancelBookingData")
    public Object[][] cancelBookingData() throws IOException {
        return DataProviderUtil.jsonData("/src/test/resources/testData_CancelBooking.json");
    }

    //needs at least one existing booking in the account; each run cancels the first one
    @Test(dataProvider = "cancelBookingData", groups = "smoke")
    public void cancelFirstBooking(HashMap<String,String> data) {
        LogingPage loginPage = new LogingPage(page, homeURL);
        DashboardPage dashboardPage = loginPage.loginToApplication(data.get("email"), data.get("password"));
        dashboardPage.waitforEventToLoad();

        MyBookingsPage myBookingsPage = dashboardPage.goToMyBookings();
        String bookingRef = myBookingsPage.getFirstBookingRef();
        System.out.println(bookingRef);

        BookingDetailsPage bookingDetailsPage = myBookingsPage.viewBookingDetails(bookingRef);

        //assert on the details page of the selected booking is displayed
        assertThat(page).hasURL(Pattern.compile(".*/bookings/\\d+$"));
        assertThat(bookingDetailsPage.getBookingRef(bookingRef)).isVisible();

        myBookingsPage = bookingDetailsPage.cancelBooking();

        //assert on the booking got cancelled successfully
        assertThat(myBookingsPage.getCancelledMessage()).isVisible();
        assertThat(page).hasURL(Pattern.compile(".*/bookings$"));

        //assert on the record disappeared from the bookings
        myBookingsPage.reloadBookings();
        assertThat(myBookingsPage.findBookingCard(bookingRef)).hasCount(0);
    }
}
