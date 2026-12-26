package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class BookingFormPage {
    Page page;
    private static final String addTicketLocator = "+";
    private static final String nameLocator = "#customerName";
    private static final String emailLocator = "you@email.com";
    private static final String phoneLocator = "#phone";
    private static final String confirmBookingLocator = "Confirm Booking";
    private static final String bookingConfirmedLocator = "Booking Confirmed! 🎉";
    private static final String bookingRefLocator = ".booking-ref";
    private static final String viewMyBookingsLocator = "View My Bookings";

    public BookingFormPage(Page page){
        this.page = page;
    }

    public void enterBookingInfo(String name, String email, String phone) {
        //add one more ticket, then fill the form with the needed parameters
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(addTicketLocator)).click();
        page.locator(nameLocator).fill(name);
        page.getByPlaceholder(emailLocator).fill(email);
        page.locator(phoneLocator).fill(phone);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(confirmBookingLocator)).click();

        //assert on the booking done correctly
        assertThat(page.getByText(bookingConfirmedLocator)).isVisible();
    }

    //the reference shown on the confirmation, after enterBookingInfo
    public String getBookingRef(){
        return page.locator(bookingRefLocator).innerText().trim();
    }

    public MyBookingsPage goToMyBookings(){
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(viewMyBookingsLocator)).click();

        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        return myBookingsPage;
    }
}
