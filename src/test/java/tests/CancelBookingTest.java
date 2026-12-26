package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.io.IOException;
import java.util.HashMap;
import java.util.regex.Pattern;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.BookingDetailsPage;
import pages.BookingFormPage;
import pages.DashboardPage;
import pages.EventPage;
import pages.LogingPage;
import pages.MyBookingsPage;
import utils.DataProviderUtil;

public class CancelBookingTest extends TestBase {

    private static final String homeURL = "https://eventhub.rahulshettyacademy.com/";

    @DataProvider(name = "cancelBookingData")
    public Object[][] cancelBookingData() throws IOException {
        return DataProviderUtil.jsonData("/src/test/resources/testData_CancelBooking.json");
    }

    //creates its own booking then cancels it, so it doesn't depend on existing bookings in the account
    @Test(dataProvider = "cancelBookingData", groups = "smoke")
    public void cancelBooking(HashMap<String,String> data) {
        LogingPage loginPage = new LogingPage(page, homeURL);
        DashboardPage dashboardPage = loginPage.loginToApplication(data.get("email"), data.get("password"));
        dashboardPage.waitforEventToLoad();

        //create the booking that will be cancelled
        EventPage eventPage = new EventPage(page);
        eventPage.goTo();
        BookingFormPage bookingFormPage = eventPage.proceedToBooking(eventPage.findEventCard(data.get("eventTitle")));
        bookingFormPage.enterBookingInfo(data.get("name"), data.get("email"), data.get("phoneNumber"));
        String bookingRef = bookingFormPage.getBookingRef();
        System.out.println(bookingRef);

        //assert on the new booking got added to my bookings page
        MyBookingsPage myBookingsPage = bookingFormPage.goToMyBookings();
        assertThat(myBookingsPage.findBookingCard(bookingRef)).isVisible();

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
