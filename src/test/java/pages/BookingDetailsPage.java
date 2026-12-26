package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class BookingDetailsPage {
    Page page;

    private static final String cancelBookingLocator = "Cancel Booking";
    private static final String confirmCancelLocator = "confirm-dialog-yes";

    public BookingDetailsPage(Page page){
        this.page = page;
    }

    public Locator getBookingRef(String bookingRef){
        return page.getByRole(AriaRole.MAIN).getByText(bookingRef).first();
    }

    public MyBookingsPage cancelBooking(){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(cancelBookingLocator)).click();
        //confirm the "Cancel this booking?" dialog
        page.getByTestId(confirmCancelLocator).click();

        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        return myBookingsPage;
    }
}
