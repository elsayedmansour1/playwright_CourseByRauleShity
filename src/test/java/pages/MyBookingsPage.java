package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class MyBookingsPage {
    Page page;

    private static final String bookingCardsLocator = "booking-card";
    private static final String bookingRefLocator = ".booking-ref";
    private static final String viewDetailsLocator = "View Details";
    private static final String bookingCancelledLocator = "Booking cancelled successfully";
    private static final String noBookingsLocator = "No bookings yet";

    public MyBookingsPage(Page page){
        this.page = page;
    }

    public Locator waitforBookingsToLoad(){
        Locator allBookingsLocators = page.getByTestId(bookingCardsLocator);
        assertThat(allBookingsLocators.first()).isVisible();
        return allBookingsLocators;
    }

    public Locator findBookingCard(String bookingRef){
        return page.getByTestId(bookingCardsLocator).filter(new Locator.FilterOptions().setHasText(bookingRef));
    }

    public String getFirstBookingRef(){
        return waitforBookingsToLoad().first().locator(bookingRefLocator).innerText();
    }

    public BookingDetailsPage viewBookingDetails(String bookingRef){
        findBookingCard(bookingRef)
            .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(viewDetailsLocator)).click();

        BookingDetailsPage bookingDetailsPage = new BookingDetailsPage(page);
        return bookingDetailsPage;
    }

    public Locator getCancelledMessage(){
        return page.getByText(bookingCancelledLocator);
    }

    public void reloadBookings(){
        page.reload();
        //wait until the list is loaded: either a booking card or the empty list message
        Locator loadedBookings = page.getByTestId(bookingCardsLocator).or(page.getByText(noBookingsLocator));
        assertThat(loadedBookings.first()).isVisible();
    }
}
